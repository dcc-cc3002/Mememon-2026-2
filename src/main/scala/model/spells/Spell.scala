package cl.uchile.dcc
package model.spells

import cl.uchile.dcc.model.Panel
import model.units.gameUnit
import model.Source

abstract class Spell(val name: String, val manaCost: Int) {
  require(manaCost>=0)
  def spellType: String
  def castOnUnit(source: Source, target: gameUnit): Unit =
    throw new IllegalArgumentException("El hechizo no puede tener un unit como objetivo")
  def castOnPanel(source: Source, panel: Panel): Unit =
    throw new IllegalArgumentException("El hechizo no puede tener un panel como objetivo")
    
  protected def prepare(source: Source): Int ={
    if(!source.allowedSpellTypes.contains(spellType)){
      throw new IllegalArgumentException("El pesonaje no puede usar este hechizo")
    }
    source.useMana(manaCost)
    val baseDamage = source.magicAttackPoints
    val bonus = source.consumeMagicStrenghtBonus()

    (baseDamage*(bonus+1)).toInt
  }
}