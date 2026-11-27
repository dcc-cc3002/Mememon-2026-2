package cl.uchile.dcc
package model.player

import model.entities.Entity

import scala.collection.mutable.ListBuffer

class player:
  protected var Defeated : Boolean = false
  protected val EntitiesList : ListBuffer[Entity] = ListBuffer.empty
  
