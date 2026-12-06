package cl.uchile.dcc
package model.spells

import model.spells.Spell
import model.Source
import model.units.Character
import model.units.gameUnit


class Thunder extends Spell("Thunder", 20) {
  override def spellType: String= "thunder"
  override def castOnUnit(source: Source, target: gameUnit): Unit ={
    val damage = prepare(source)
    target.receiveMagicDamage(damage)
  }
}