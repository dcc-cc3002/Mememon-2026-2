package cl.uchile.dcc
package model.units

import model.Target
import model.Source
import model.actions.{Action, Attack, Move}
import model.spells.Spell

abstract class gameUnit(val name: String,
                        var healthPoints: Int,
                        val defensePoints: Int,
                        val weight: Int
) extends Source with Target {
  require(healthPoints>0)
  require(defensePoints >= 0)
  require(weight >= 0)
  
  def isDefeated: Boolean = healthPoints <= 0
  def actions: List[Action]
  val maxHealthPoints: Int = healthPoints
  def effectiveDefensePoints: Int = defensePoints
  def maxActionBar: Double = weight.toDouble
  
  def receiveMagicDamage(damage: Int): Unit = {
    healthPoints = math.max(0, healthPoints - math.max(0, damage))
  }
  
  override def movingUnit: gameUnit = this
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