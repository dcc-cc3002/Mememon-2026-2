package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Shared statistics and action-bar contract for battle units. */
trait Entity extends Source with Target:
  /** Concrete gameplay role used to describe the unit without runtime type inspection. */
  def role: UnitRole
  /** Unit's display name. */
  def name: String
  /** Current hit points. */
  def hp: Int
  /** Updates current hit points and notifies observers when this unit is defeated.
    *
    * @param value the new hit-point value
    */
  def hp_=(value: Int): Unit
  /** Subscribes to this unit's defeat event.
    *
    * @param observer the observer to register
    */
  def addObserver(observer: EntityObserver): Unit
  /** Removes an observer from this unit's defeat events.
    *
    * @param observer the observer to remove
    */
  def removeObserver(observer: EntityObserver): Unit
  /** Damage reduction. */
  def defense: Int
  /** Base unit weight. */
  def weight: Int
  /** Action-bar capacity, including equipment where relevant. */
  def maxActionBar: Double
  /** Maximum hit points set at construction. */
  def maxHp: Int
  /** Panel currently occupied by the unit, if any. */
  def currentPanel: Option[Panel]
  /** Updates the panel currently occupied by the unit.
    * @param panel the new panel, or `None` when the unit is off the board
    */
  def currentPanel_=(panel: Option[Panel]): Unit
