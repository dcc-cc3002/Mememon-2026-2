package cl.uchile.dcc
package model.units

import model.Target
import model.Source
import model.actions.{Action, Attack, Move}
import model.spells.Spell

abstract class Unit(val name: String,
                    var healthPoints: Int,
                    val defensePoints: Int,
                    val weight: Int
) extends Source with Target {
  def isDefeated: Boolean = healthPoints <= 0
  def actions: List[Action]
  val maxHealthPoints: Int = healthPoints
  private def effectiveDefensePoints: Int = defensePoints

  private def receiveMagicDamage(damage: Int): scala.Unit = {
    healthPoints = math.max(0, healthPoints - math.max(0, damage))
  }
  
  override def movingUnit: Unit = this
  override def receiveAttack(source: Source): scala.Unit = {
    val damage = math.max(0, source.physicalAttackPoints - effectiveDefensePoints)
    receiveMagicDamage(damage)
  }

  override def receiveSpell(source: Source, spell: Spell): Unit = {
    spell.castOnUnit(source, this)
  }
  def receiveHeal(amount: Int): Unit = {
    throw new IllegalArgumentException("Este unit no puede ser sanado")
  }
  def receivePurification(damage: Int): Unit = {
    throw new IllegalArgumentException("Este unit no puede ser purificado")
  }
}