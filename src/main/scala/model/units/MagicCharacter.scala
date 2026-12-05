package cl.uchile.dcc
package model.units

import model.spells.Spell

import cl.uchile.dcc.model.actions.{Action, ThrowSpell}

abstract class MagicCharacter(name: String,
                              healthPoints: Int,
                              defensePoints: Int,
                              weight: Int,
                              var manaPoints: Int
                             ) extends Character(name, healthPoints, defensePoints, weight){
  override val maxManaPoints: Int = manaPoints
  def availableSpells: List[Spell]

  override def allowedSpellTypes: Set[String] = {
    availableSpells.map(_.spellType).toSet
  }

  override def actions: List[Action] = {
    super.actions ++ availableSpells.map(spell => new ThrowSpell(spell))
  }
  override def useMana(amount: Int): scala.Unit ={
    if(amount <0 || manaPoints < amount){
      throw new IllegalArgumentException("Maná insuficiente")
    }
    manaPoints -= amount
  }
  override def recoverMana(amount: Int): scala.Unit = {
    manaPoints = math.min(maxManaPoints, manaPoints+math.max(0,amount))
  }

  override def increaseMagicStrengthBonus(amount: Double): Unit = {
    bonusMagicStrength = amount
  }
}