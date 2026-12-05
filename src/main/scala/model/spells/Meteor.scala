package cl.uchile.dcc
package model.spells

import model.spells.Spell

import cl.uchile.dcc.model.Source
import cl.uchile.dcc.model.Panel

import scala.sys.process.ProcessBuilder

class Meteor extends Spell("Meteor", 50) {
  override def spellType: String = "meteor"

  override def castOnPanel(source: Source, panel: Panel): Unit = {
    val damage = prepare(source)
    panel.allUnits.foreach(_.receiveMagicDamage(damage))
  }
}