package cl.uchile.dcc
package model.spells

import model.spells.Spell
import model.Source
import scala.sys.process.ProcessBuilder

class HealSpell extends Spell("Heal", 15) {
  override def spellType: String = "heal"

  override def castOnUnit(source: Source, target: Unit): Unit = {
    val magicDamage = prepare(source)
    val recoveredHealth = (target.maxHealthPoints*0.2).toInt + magicDamage/4
    target.receiveHeal(recoveredHealth)
  }
}