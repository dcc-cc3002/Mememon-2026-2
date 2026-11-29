package cl.uchile.dcc
package model.player

import model.entities.Entity

import scala.collection.mutable.ListBuffer

class Player:
  private var Defeated : Boolean = false
  private val EntitiesList : ListBuffer[Entity] = ListBuffer.empty
  
  def IsDefeated : Boolean = Defeated
  def ShowEntitiesList : ListBuffer[Entity] = EntitiesList