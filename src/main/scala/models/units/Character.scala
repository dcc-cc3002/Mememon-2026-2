package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Public contract for playable characters, kept separate from their implementation base class. */
trait Character extends Entity with Source:
  /** Class role used for UI, factories and tests without inspecting runtime classes. */
  override def role: UnitRole
  /** Current hit points, which may change through combat or potions. */
  /** Updates current hit points. @param value the new hit-point value */
  override def hp_=(value: Int): Unit
  /** Current defense, which may change through a potion. */
  /** Updates current defense. @param value the new defense value */
  def defense_=(value: Int): Unit
  /** Items currently held by the character. */
  def inventory: List[Potion]
  /** Replaces the character's potion inventory. */
  def inventory_=(value: List[Potion]): Unit
  /** Weapon currently used by the character. */
  def equippedWeapon: Option[Weapon]
  /** Updates the currently equipped weapon. @param value the weapon, or `None` */
  def equippedWeapon_=(value: Option[Weapon]): Unit
  /** Weapons the character owns but has not equipped. */
  def weaponInventory: List[Weapon]
  /** Replaces the character's unequipped weapon inventory. */
  def weaponInventory_=(value: List[Weapon]): Unit
  /** Adds a newly acquired weapon to the inventory.
    * @param weapon the weapon to add
    */
  def addWeaponToInventory(weapon: Weapon): Unit
  /** Actions available to the character. */
  def availableActions: List[Action]
  /** Replaces the actions available to the character. */
  def availableActions_=(value: List[Action]): Unit
  /** Weapon categories accepted by this character's class. */
  def allowedWeapons: Set[WeaponKind]
  /** Checks a weapon against the accepted categories.
    * @param weapon the weapon to check
    * @return `true` if its category is allowed
    */
  def canEquip(weapon: Weapon): Boolean
  /** Equips a valid weapon owned by this character.
    *
    * @param weapon the weapon to equip
    * @return `true` when the weapon was equipped
    */
  def equip(weapon: Weapon): Boolean
  /** Attempts to cast a spell against a target.
    *
    * @param action the spell to cast
    * @param target the recipient of the spell
    * @return `true` when the target accepts the spell
    */
  def castSpell(action: Spell, target: Target): Boolean
  /** Restores mana, up to the character's maximum when applicable.
    *
    * @param amount the amount to restore
    */
  def restoreMana(amount: Int): Unit
  /** Maximum mana capacity, or zero when this character has no mana. */
  def maxManaValue: Int
  /** Whether this character may consume magical potions. */
  def canUseMagic: Boolean
  /** Applies a 50% bonus to the next successful spell when supported. */
  def boostNextSpell(): Unit

