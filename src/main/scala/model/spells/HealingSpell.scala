package cl.uchile.dcc
package model.spells

import model.spells.Spell
import model.Source
import model.units.{Character, gameUnit}

class HealingSpell extends Spell("Healing", 15) {
  override def spellType: String = "healing"

  override def castOnUnit(source: Source, target: gameUnit): Unit = {
    val magicDamage = prepare(source)
    val recoveredHealth = (target.maxHealthPoints*0.2).toInt + magicDamage/4
    target.receiveHeal(recoveredHealth)
  }
}