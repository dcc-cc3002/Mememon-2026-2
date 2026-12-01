package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Enemy unit that attacks characters and receives character attacks or purifying spells.
  *
  * @param name the enemy's display name
  * @param initialHp the enemy's starting hit points
  * @param defense the enemy's damage reduction
  * @param weight the enemy's action-bar capacity
  * @param attack the enemy's physical attack value
  */
class Enemy(name: String, initialHp: Int, defense: Int, weight: Int, val attack: Int)
    extends EntityAttributes(name, initialHp, defense, weight):
  /** Identifies this unit as an enemy. */
  override val role: UnitRole = UnitRole.Enemy
  /** Panel currently occupied by this enemy, if any. */
  var currentPanel: Option[Panel] = None
  /** Actions available to this enemy. */
  var availableActions: List[Action] = List(new AttackAction(), new MoveAction())

  /** Selects the enemy branch of action dispatch. */
  override protected def dispatchAction(action: Action, target: Target): Boolean = action.executeByEnemy(this, target)

  /** Receives a character attack using weapon attack points minus defense. */
  override def receiveAttackFromCharacter(action: AttackAction, source: Character): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    val weaponDamage = source.equippedWeapon.fold(0)(_.attackPoints)
    hp = math.max(0, hp - math.max(0, weaponDamage - defense))
    if hp == 0 then currentPanel.foreach(_.removeUnit(this))
    true

  /** Rejects healing, which is restricted to characters. */
  override def receiveHeal(action: HealAction, source: MagicianCharacter): Boolean =
    throw new IllegalArgumentException("Healing can only be received by characters.")

  /** Applies the current-HP purification formula. */
  override def receivePurify(action: PurifyAction, source: MagicianCharacter): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    hp = math.max(0, hp - action.damage(source, hp))
    if hp == 0 then currentPanel.foreach(_.removeUnit(this))
    true

  /** Receives damage from a thunder spell. */
  override def receiveThunder(action: ThunderAction, source: MagicianCharacter): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    hp = math.max(0, hp - action.magicDamage(source))
    if hp == 0 then currentPanel.foreach(_.removeUnit(this))
    true

  /** Rejects attacks from another enemy. */
  override def receiveAttackFromEnemy(action: AttackAction, source: Enemy): Boolean = false
  /** Rejects weapon equipping by characters on an enemy. */
  override def receiveEquipFromCharacter(action: EquipAction, source: Character): Boolean = false
  /** Rejects weapon equipping by enemies. */
  override def receiveEquipFromEnemy(action: EquipAction, source: Enemy): Boolean = false
