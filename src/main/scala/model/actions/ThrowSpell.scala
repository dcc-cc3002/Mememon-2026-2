package cl.uchile.dcc
package model.actions

import model.{Source, Target}
import model.spells.Spell

/** cast a spell on a target
 * @param spell is the spell to cast
 *  @constructor creates an action that cast a given spell
 */

class ThrowSpell(val spell: Spell) extends Action {
  override def id: String = "throwSpell"

  override def doAction(source: Source, target: Target): Unit = {
    target.receiveSpell(source, spell)
  }
}