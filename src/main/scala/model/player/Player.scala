package cl.uchile.dcc
package model.player

import model.entities.Entity

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.patronObserver.BaseSubject

import scala.collection.mutable.ListBuffer

class Player(val Name:String) extends BaseSubject[String]:
  private var Defeated : Boolean = false
  private val EntitiesList : ListBuffer[Entity] = ListBuffer.empty
  val ItemsList : ListBuffer[Item] = ListBuffer.empty
  
  def IsDefeated : Boolean = Defeated
  def ShowEntitiesList : ListBuffer[Entity] = EntitiesList

  def Summon(entity:Entity) : Unit =
    EntitiesList += entity
  
  def BuryEntity(entity:Entity) : Unit =
    EntitiesList -= entity

  def AllDead(): Boolean = {
    var allDead: Boolean = true
    for (unit <- EntitiesList) {
      if (unit.HP > 0) {
        allDead = false
      }
    }
    if allDead then {
      Defeated = true
      notifyObservers(s"${Name} doesn't have any troop left")
    }
    allDead
  }