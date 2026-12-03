package cl.uchile.dcc
package model.turnScheduler

import model.entities.Entity

import scala.collection.mutable.ListBuffer

/** Manages the turn order of combat units based on their weight and action bar progress.
 *
 * Units accumulate action bar points until reaching their maximum threshold
 * (`weight + 0.5 * weaponWeight` for characters, `weight` for enemies). When multiple
 * units complete their bars simultaneously, priority is granted in descending order of surplus.
 *
 * @constructor Creates an empty turn scheduler.
 */
class TurnScheduler:
  private val entities: ListBuffer[Entity] = ListBuffer.empty

  /** Returns an immutable snapshot of all entities currently registered in the scheduler.
   *
   * @return A list of registered entities.
   */
  def entityList: List[Entity] = entities.toList

  /** Registers an entity in the turn scheduler.
   *
   * @param entity The entity to add.
   */
  def addEntity(entity: Entity): Unit =
    if !entities.contains(entity) then entities += entity

  /** Removes an entity from the turn scheduler.
   *
   * @param entity The entity to remove.
   */
  def deleteEntity(entity: Entity): Unit =
    entities -= entity

  /** Returns the maximum action bar threshold required for the given entity to take a turn.
   *
   * @param entity The unit to query.
   * @return `weight + 0.5 * weaponWeight` for characters, or `weight` for enemies.
   */
  def maxBar(entity: Entity): Double = entity.maxActionBar

  /** Returns the current accumulated action bar value of the given entity.
   *
   * @param entity The unit to query.
   * @return The current action bar points.
   */
  def currentBar(entity: Entity): Double = entity.currentActionBar

  /** Resets the action bar of the specified entity back to zero.
   *
   * @param entity The unit whose bar should be reset.
   */
  def resetBar(entity: Entity): Unit = entity.resetBar()

  /** Increases the action bar of all living entities in the scheduler by a given amount.
   *
   * @param value The positive increment to add to each living entity's action bar.
   */
  def addAllBars(value: Double): Unit =
    for entity <- entities if entity.hp > 0 do entity.addBar(value)

  /** Checks whether the specified entity has filled or exceeded its action bar threshold.
   *
   * @param entity The unit to check.
   * @return `true` if `currentBar(entity) >= maxBar(entity)`, `false` otherwise.
   */
  def completedBar(entity: Entity): Boolean =
    currentBar(entity) >= maxBar(entity)

  /** Returns all living entities that have completed their action bars, sorted in descending
   * order of their action bar surplus (`currentBar - maxBar`).
   *
   * @return A list of ready entities ordered from highest surplus to lowest surplus.
   */
  def completedEntities(): List[Entity] =
    entities
      .filter(e => e.hp > 0 && completedBar(e))
      .sortBy(e => -(currentBar(e) - maxBar(e)))
      .toList

  /** Returns the single living entity with the highest action bar surplus that is next to act.
   *
   * @return The entity whose turn comes next.
   * @throws NoSuchElementException if no living entity has completed its action bar.
   */
  def currentTurn: Entity =
    completedEntities().head
