package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.AbstractCharacter

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

/** Playable Knight character capable of equipping swords, bows, and daggers.
 *
 * @constructor Creates a new Knight with the given base stats.
 * @param initialHp The initial and maximum health points.
 * @param initialDefense The initial defense points.
 * @param initialWeight The base weight of the knight.
 */
class Knight(initialHp: Int, initialDefense: Int, initialWeight: Int)
  extends AbstractCharacter("Knight", initialHp, initialDefense, initialWeight):

  /** @inheritdoc */
  override protected def dispatchAction(action: Action, target: Target): Unit =
    action.executeFromKnight(this, target)
