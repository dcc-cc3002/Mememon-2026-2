package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Common inventory, equipment, movement and combat behavior for player characters.
  *
  * @param name the character's display name
  * @param initialHp the character's starting hit points
  * @param defense the character's damage reduction
  * @param weight the character's base action-bar capacity
  */
abstract class AbsCharacter(name: String, initialHp: Int, defense: Int, weight: Int)
    extends EntityAttributes(name, initialHp, defense, weight) with Character:
  /** Potions held by this character. */
  override var inventory: List[Potion] = List.empty
  /** Weapon currently equipped by this character. */
  override var equippedWeapon: Option[Weapon] = None
  /** Owned weapons that are not currently equipped. */
  override var weaponInventory: List[Weapon] = List.empty
  /** Actions available to this character. */
  override var availableActions: List[Action] = List(new AttackAction(), new MoveAction(), new EquipAction(), new UsePotionAction())
  /** Panel currently occupied by this character, if any. */
  override var currentPanel: Option[Panel] = None

  /** Weapon categories this character can equip. */
  override def allowedWeapons: Set[WeaponKind]
  /** Checks weapon eligibility against the declared categories.
    *
    * @param weapon the weapon to check
    * @return `true` if this character may equip the weapon
    */
  override def canEquip(weapon: Weapon): Boolean = allowedWeapons.contains(weapon.kind)
  /** Rejects spell casting for non-magical characters. */
  override def castSpell(action: Spell, target: Target): Boolean =
    throw new IllegalArgumentException("Only mages can cast spells.")
  /** Restores mana when supported by the concrete character. */
  override def restoreMana(amount: Int): Unit = ()
  /** Returns this character's mana capacity, or zero when it has no mana. */
  override def maxManaValue: Int = 0
  /** Reports whether this character can consume magical potions. */
  override def canUseMagic: Boolean = false
  /** Applies the one-use magic-strength potion effect when supported. */
  override def boostNextSpell(): Unit = ()

  /** Calculates action-bar capacity using the equipped weapon's weight.
    *
    * @return base weight plus half the equipped weapon's weight, if present
    */
  override def maxActionBar: Double = weight + equippedWeapon.fold(0.0)(weapon => 0.5 * weapon.weaponWeight)

  /** Equips a weapon after checking the character's class restriction. */
  override def equip(weapon: Weapon): Boolean =
    require(hp > 0, "A defeated unit cannot equip weapons.")
    require(canEquip(weapon), "This character cannot equip this weapon type.")
    require(weapon.owner == this || weaponInventory.contains(weapon), "The character does not own this weapon.")
    equippedWeapon.foreach(current => weaponInventory = weaponInventory :+ current)
    weaponInventory = weaponInventory.filterNot(_ eq weapon)
    weapon.owner = this
    equippedWeapon = Some(weapon)
    true

  /** Adds an owned weapon unless it is already held or equipped. */
  override def addWeaponToInventory(weapon: Weapon): Unit =
    if !weaponInventory.contains(weapon) && !equippedWeapon.contains(weapon) then
      weaponInventory = weaponInventory :+ weapon

  /** Selects the character branch of action dispatch. */
  override protected def dispatchAction(action: Action, target: Target): Boolean = action.executeByCharacter(this, target)

  /** Receives damage from an enemy, reducing HP to a minimum of zero. */
  override def receiveAttackFromEnemy(action: AttackAction, source: Enemy): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    hp = math.max(0, hp - math.max(0, source.attack - defense))
    if hp == 0 then currentPanel.foreach(_.removeUnit(this))
    true

  /** Rejects attacks from another character. */
  override def receiveAttackFromCharacter(action: AttackAction, source: Character): Boolean = false

  /** Equips or removes this character's weapon. */
  override def receiveEquipFromCharacter(action: EquipAction, source: Character): Boolean =
    require(hp > 0, "A defeated unit cannot equip weapons.")
    if this != source then false
    else action.weaponToEquip match
      case Some(weapon) => equip(weapon)
      case None =>
        equippedWeapon.foreach(current => weaponInventory = weaponInventory :+ current)
        equippedWeapon = None
        true

  /** Rejects equip interactions from enemies. */
  override def receiveEquipFromEnemy(action: EquipAction, source: Enemy): Boolean = false

  /** Restores HP without exceeding this character's maximum. */
  override def receiveHeal(action: HealAction, source: MagicianCharacter): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    hp = math.min(maxHp, hp + action.healAmount(source))
    true

  /** Rejects purification, which is restricted to enemies. */
  override def receivePurify(action: PurifyAction, source: MagicianCharacter): Boolean =
    throw new IllegalArgumentException("Purification can only be received by enemies.")

  /** Receives dark spell damage from Trueno. */
  override def receiveThunder(action: ThunderAction, source: MagicianCharacter): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    hp = math.max(0, hp - action.magicDamage(source))
    if hp == 0 then currentPanel.foreach(_.removeUnit(this))
    true

  /** Consumes a selected potion from this character's inventory. */
  override def receivePotion(action: UsePotionAction, source: Character): Boolean =
    require(source.hp > 0, "A defeated unit cannot use potions.")
    if source != this then false
    else
      action.potion.orElse(source.inventory.headOption) match
        case Some(potion) if source.inventory.contains(potion) && potion.canUse(source) =>
          potion.applyTo(source)
          source.inventory = source.inventory.filterNot(_ eq potion)
          true
        case _ => false
