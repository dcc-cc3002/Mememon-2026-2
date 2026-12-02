package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Common implementation of unit state and action dispatch.
  *
  * @param name the unit's display name
  * @param hp the unit's initial hit points
  * @param defense the unit's damage reduction
  * @param weight the unit's base action-bar capacity
  */
abstract class EntityAttributes(val name: String, initialHp: Int, var defense: Int, val weight: Int)
    extends Entity with Source with Target:
  private var currentHp: Int = initialHp
  private var observers: List[EntityObserver] = Nil

  /** Current hit points. */
  override def hp: Int = currentHp

  /** Updates hit points and notifies observers on the transition to defeat. */
  override def hp_=(value: Int): Unit =
    val wasAlive = currentHp > 0
    currentHp = value
    if wasAlive && currentHp <= 0 then observers.foreach(_.onEntityDefeated(this))

  /** Subscribes an observer to this unit's defeat event. */
  override def addObserver(observer: EntityObserver): Unit =
    if !observers.contains(observer) then observers = observers :+ observer

  /** Removes an observer from this unit's defeat events. */
  override def removeObserver(observer: EntityObserver): Unit =
    observers = observers.filterNot(_ == observer)

  /** Applies non-negative damage and removes a defeated unit from its panel.
    *
    * @param amount raw damage before clamping at zero
    * @return `true` when the unit accepted the damage
    */
  protected final def receiveDamage(amount: Int): Boolean =
    require(hp > 0, "A defeated unit cannot receive actions.")
    hp = math.max(0, hp - math.max(0, amount))
    if hp == 0 then currentPanel.foreach(_.removeUnit(this))
    true

  /** Maximum hit points captured from the unit's initial life value. */
  override val maxHp: Int = hp
  /** Uses base unit weight as action-bar capacity.
    *
    * @return the base action-bar capacity
    */
  override def maxActionBar: Double = weight.toDouble
  /** Dispatches the action to the concrete unit type.
    *
    * @param action the action to execute
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  protected def dispatchAction(action: Action, target: Target): Boolean
  /** Executes an available action after checking that the unit is alive.
    * The concrete unit selects its source overload, then the action calls the
    * target's typed callback to complete Double Dispatch.
    *
    * @param action the action to execute
    * @param target the target receiving the action
    * @return whether the action succeeded
    */
  override def doAction(action: Action, target: Target): Boolean =
    require(hp > 0, "A defeated unit cannot perform actions.")
    if availableActions.exists(_.id == action.id) then dispatchAction(action, target) else false
