package cl.uchile.dcc
package model.entities.enemy

import model.entities.AbstractEntity

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.interactions.Target

class Enemy(protected var _Attack:Int, InitialHP:Int, InitialDefense:Int, InitialWeight:Int ) extends AbstractEntity("Enemy",InitialHP,InitialDefense,InitialWeight):
  def AttackPoints : Int = _Attack
  
  override def Damage: Int = AttackPoints

  override def doAction(action: Action, target: Target): Unit =
    action.executeFromEnemy(this,target)

