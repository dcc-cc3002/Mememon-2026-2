package cl.uchile.dcc
package model.players

import model.units.UnitsCommon
import model.observers.{Observer, Subject}


/** Contract for the players that control units.
 *
 * A player observes its units, and it is a subject that notifies its observers,
 * sending itself, at the moment all its units are defeated.
 */
trait PlayerContract extends Subject[PlayerContract] with Observer[UnitsCommon] {
  /** Returns the units of the player. */
  def units: List[UnitsCommon]
  /** Returns true if none of the units of the player is alive. */
  def defeated(): Boolean
}