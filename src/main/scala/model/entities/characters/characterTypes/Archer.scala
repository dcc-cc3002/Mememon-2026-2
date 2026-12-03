package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.AbstractCharacter

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

/** Playable Archer character capable of equipping bows, swords, and wands.
 *
 * @constructor Creates a new Archer with the given base stats.
 * @param initialHp The initial and maximum health points.
 * @param initialDefense The initial defense points.
 * @param initialWeight The base weight of the archer.
 */
class Archer(initialHp: Int, initialDefense: Int, initialWeight: Int)
  extends AbstractCharacter("Archer", initialHp, initialDefense, initialWeight):

  /** @inheritdoc */
  override protected def dispatchAction(action: Action, target: Target): Unit =
    action.executeFromArcher(this, target)
