package cl.uchile.dcc
package models.spells

import model.spells.Spell
import model.Source

class Thunder extends Spell("Thunder", 20) {
  override def spellType: String= "thunder"
  override def castOnUnit(source: Source, target: Unit): scala.Unit ={
    val damage = prepare(source)
    target.receiveMagicDamage(damage)
  }
}