package cl.uchile.dcc
package model.map

import cl.uchile.dcc.model.entities.Entity

import scala.collection.mutable.ListBuffer

class Panel(val x: Int, val y: Int):
  private val EntityList : ListBuffer[Entity] = ListBuffer.empty
  
  var North : Option[Panel] = None
  var South : Option[Panel] = None
  var East : Option[Panel] = None
  var West : Option[Panel] = None
  
  def ShowEntities : List[Entity] = EntityList.toList
