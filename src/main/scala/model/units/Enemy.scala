package cl.uchile.dcc
package model.units

import model.actions.{Action, Move, Attack}

class Enemy(name: String,
           healthPoints: Int,
           val attackPoints: Int,
           defensePoints: Int,
           weight: Int
           ) extends gameUnit(name, healthPoints, defensePoints, weight){
  require(attackPoints >= 0)
  
  override def actions: List[Action] = {
    List(new Attack)
  }
  override def physicalAttackPoints: Int = attackPoints
  
  override def receivePurification(damage: Int): Unit = {
    receiveMagicDamage(damage)
  }
}