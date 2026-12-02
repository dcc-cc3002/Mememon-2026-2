package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Stores the game units controlled by a player.
  *
  * @param initialUnits the game units controlled by this player
  */
class Player(initialUnits: List[Entity] = List.empty) extends EntityObserver:
  private var units: List[Entity] = Nil
  private var observers: List[PlayerObserver] = Nil
  private var defeatReported: Boolean = false

  /** Units currently controlled by this player. */
  def playerUnits: List[Entity] = units

  /** Replaces the units controlled by this player.
    *
    * @param value the new roster
    */
  def playerUnits_=(value: List[Entity]): Unit =
    units.foreach(_.removeObserver(this))
    units = value
    defeatReported = false
    units.foreach(_.addObserver(this))
    if units.nonEmpty then checkDefeat()

  /** Returns whether every unit in the roster has been defeated.
    *
    * @return `true` if no living unit remains
    */
  def isDefeated: Boolean = playerUnits.forall(_.hp <= 0)

  /** Subscribes to this group's defeat event.
    *
    * @param observer the listener to notify
    */
  def addObserver(observer: PlayerObserver): Unit =
    val alreadySubscribed = observers.contains(observer)
    if !alreadySubscribed then observers = observers :+ observer
    if isDefeated && !alreadySubscribed then
      defeatReported = true
      observer.onPlayerDefeated(this)

  /** Removes a listener from this group's defeat events.
    *
    * @param observer the listener to remove
    */
  def removeObserver(observer: PlayerObserver): Unit =
    observers = observers.filterNot(_ == observer)

  /** Notifies subscribers once this group has no living units. */
  def checkDefeat(): Unit =
    if isDefeated && !defeatReported then
      defeatReported = true
      observers.foreach(_.onPlayerDefeated(this))
    else if !isDefeated then defeatReported = false

  /** Rechecks group defeat after one of its units reaches zero HP. */
  override def onEntityDefeated(entity: Entity): Unit = checkDefeat()

  playerUnits = initialUnits
