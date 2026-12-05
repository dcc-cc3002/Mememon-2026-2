package cl.uchile.dcc
package model.spells

import model.spells.Spell
import model.Source
import scala.sys.process.ProcessBuilder

class Purification extends Spell("Purification", 25) {
  override def spellType: String = "purification"

  override def castOnUnit(source: Source, target: Unit): Unit = {
    val magicDamage = prepare(source)
    val damage = (target.healthPoints*0.15).toInt + magicDamage/2
    target.receivePurification(damage)
  }
}