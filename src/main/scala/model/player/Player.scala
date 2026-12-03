package cl.uchile.dcc
package model.player

import model.entities.Entity

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.patronObserver.{BaseSubject, Observer, Subject}

import scala.collection.mutable.ListBuffer

/** Represents a player controlling a team of units and a shared item pool.
 *
 * Observes its summoned [[Entity]] units to immediately detect when the entire team has been
 * defeated, notifying attached observers (such as [[controller.GameController]]).
 *
 * @constructor Creates a new player with the given name.
 * @param name The display name of the player.
 */
class Player(val name: String) extends BaseSubject[String] with Observer[Entity]:
  private var defeated: Boolean = false
  private val entities: ListBuffer[Entity] = ListBuffer.empty
  private val items: ListBuffer[Item] = ListBuffer.empty

  /** Indicates whether all units belonging to this player have been defeated.
   *
   * @return `true` if the player is defeated, `false` otherwise.
   */
  def isDefeated: Boolean = defeated

  /** Returns an immutable list of all units controlled by this player.
   *
   * @return A list of the player's entities.
   */
  def entitiesList: List[Entity] = entities.toList

  /** Returns an immutable list of items held by this player.
   *
   * @return A list of the player's items.
   */
  def itemsList: List[Item] = items.toList

  /** Adds a unit to this player's team and attaches this player as an observer of the unit.
   *
   * @param entity The unit to add to the player's roster.
   */
  def summon(entity: Entity): Unit =
    if !entities.contains(entity) then
      entities += entity
      entity.attach(this)

  /** Removes a unit from this player's team and detaches this player from observing it.
   *
   * @param entity The unit to remove.
   */
  def buryEntity(entity: Entity): Unit =
    entities -= entity
    entity.detach(this)

  /** Adds an item to this player's item pool.
   *
   * @param item The item to add.
   */
  def addItem(item: Item): Unit =
    items += item

  /** Removes an item from this player's item pool.
   *
   * @param item The item to remove.
   */
  def removeItem(item: Item): Unit =
    items -= item

  /** Checks whether all units in this player's roster have zero HP.
   *
   * If the roster is non-empty and all units have `hp <= 0`, marks the player as defeated
   * and notifies attached observers.
   *
   * @return `true` if all units are defeated, `false` otherwise.
   */
  def allDead(): Boolean =
    val everyoneDead = entities.nonEmpty && entities.forall(_.hp <= 0)
    if everyoneDead && !defeated then
      defeated = true
      notifyObservers(s"Game Over! $name has been defeated because all units have fallen.")
    everyoneDead

  /** @inheritdoc */
  override def update(subject: Subject[Entity], response: Entity): Unit =
    allDead()
