package cl.uchile.dcc
package model.actions

import model.{Source, Target}
import model.spells.Spell

class ThrowSpell(val spell: Spell) extends Action {
  override def id: String = "throwSpell"

  override def doAction(source: Source, target: Target): Unit = {
    target.receiveSpell(source, spell)
  }
}