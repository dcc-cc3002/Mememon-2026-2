package cl.uchile.dcc
package model.units

import model.spells.{HealSpell, Purification, Spell}

class WhiteMagician(
                     name: String,
                     healthPoints: Int,
                     defensePoints: Int,
                     weight: Int,
                     manaPoints: Int
                   ) extends MagicCharacter(name, healthPoints, defensePoints, weight, manaPoints){
  override def allowedWeapons: Set[String] = {
    Set("bow", "wand", "staff")
  }

  override def availableSpells: List[Spell] = {
    List(new HealSpell, new Purification)
  }
} 