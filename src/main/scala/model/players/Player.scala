package cl.uchile.dcc
package model.players

import model.observers.{BaseSubject, Subject}
import model.units.UnitsCommon

/** A player of the game.
 *
 * It observes its units: when one of them is defeated and the player has no units alive,
 * it notifies its observers.
 *
 * @param units The units controlled by the player.
 */
class Player(val units: List[UnitsCommon]) extends BaseSubject[PlayerContract] with PlayerContract {
  override def defeated(): Boolean = units.forall(_.health <= 0)

  // Observer, a unit of the player was defeated
  override def update(subject: Subject[UnitsCommon], response: UnitsCommon): Unit = {
    if (defeated()) {
      notifyObservers(this)
    }
  }
}