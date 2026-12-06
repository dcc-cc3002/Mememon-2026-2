package cl.uchile.dcc
package model.spells

import model.spells.Spell
import model.units.gameUnit
import cl.uchile.dcc.model.{Source, Panel}

class Meteor extends Spell("Meteor", 50) {
  override def spellType: String = "meteor"

  override def castOnPanel(source: Source, panel: Panel): Unit = {
    val damage = prepare(source)
    panel.allUnits.foreach{ unit => 
      unit.receiveMagicDamage(damage)
    }
  }
}