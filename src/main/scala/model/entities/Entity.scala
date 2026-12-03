package cl.uchile.dcc
package model.entities

import model.interactions.{Source, Target}

import cl.uchile.dcc.model.map.Panel
import cl.uchile.dcc.model.patronObserver.Subject

import scala.collection.mutable.ListBuffer

/** Represents any combatant unit in the game, both as an action [[Source]] and [[Target]].
 *
 * Entities are observable subjects that notify listeners (such as their owning [[model.player.Player]])
 * when they are defeated.
 */
trait Entity extends Source with Target with Subject[Entity]:

  /** Returns the display name of the unit.
   *
   * @return The unit name.
   */
  def name: String

  /** Returns the current health points of the unit.
   *
   * @return Current HP (greater than or equal to 0).
   */
  def hp: Int

  /** Returns the maximum health points of the unit.
   *
   * @return Maximum HP.
   */
  def maxHp: Int

  /** Returns the current defense points of the unit.
   *
   * @return Current defense value.
   */
  def defense: Int

  /** Returns the base weight of the unit.
   *
   * @return Base weight.
   */
  def weight: Int

  /** Returns the maximum action bar threshold required for this unit to act.
   *
   * @return The maximum action bar value (`weight + 0.5 * weaponWeight` for characters, `weight` for enemies).
   */
  def maxActionBar: Double

  /** Returns the current accumulated value of this unit's action bar.
   *
   * @return Current action bar progress.
   */
  def currentActionBar: Double

  /** Returns the panel currently occupied by this unit, if placed on the map.
   *
   * @return `Some(panel)` if positioned on a map panel, or `None` otherwise.
   */
  def currentPosition: Option[Panel]

  /** Updates the panel position of this unit.
   *
   * @param panel The new panel position, or `None` to remove from the map.
   */
  private[model] def setPosition(panel: Option[Panel]): Unit

  /** Returns the list of action names available to this unit.
   *
   * @return An immutable list of action identifiers.
   */
  def availableActions: List[String]

  /** Increases this unit's action bar by a positive increment.
   *
   * @param value The amount to add to the action bar (ignored if non-positive).
   */
  def addBar(value: Double): Unit

  /** Resets this unit's action bar back to zero after taking a turn. */
  def resetBar(): Unit

  /** Applies area damage from a Meteorite spell to this unit.
   *
   * @param value The magical damage value inflicted by Meteorite.
   */
  def receiveDamageFromMeteorite(value: Int): Unit
