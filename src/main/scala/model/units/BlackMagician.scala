package cl.uchile.dcc
package model.units

import model.spells.{Spell, Thunder, Meteor}

class BlackMagician(
                   name: String,
                   healthPoints: Int,
                   defensePoints: Int,
                   weight: Int,
                   manaPoints: Int
                   ) extends MagicCharacter(name, healthPoints, defensePoints, weight, manaPoints){
  override def allowedWeapons: Set[String] = {
    Set("dagger", "wand", "staff")
  }

  override def availableSpells: List[Spell] = {
    List(new Thunder, new Meteor)
  }
}