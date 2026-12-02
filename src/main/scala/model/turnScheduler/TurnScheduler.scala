package cl.uchile.dcc
package model.turnScheduler

import model.entities.Entity

import scala.collection.mutable.ListBuffer

class TurnScheduler:
  private val EntityList : ListBuffer[Entity] = ListBuffer.empty
  def ShowEntityList : ListBuffer[Entity] = EntityList

  def AddEntity(entity : Entity) : Unit = EntityList += entity
  def DeleteEntity(entity : Entity) : Unit = EntityList -= entity

  def MaxBar(entity : Entity) : Int = entity.Weight
  def CurrentBar(entity : Entity) : Int = entity.ShowActionBar
  def ResetBar(entity : Entity) : Unit = entity.ResetBar()
  def AddAllBars(value: Int) : Unit = for entity <- EntityList do entity.AddBar(value)
  def CompletedBar(entity: Entity) : Boolean = CurrentBar(entity)>=MaxBar(entity)
  def CompletedEntities(): ListBuffer[Entity] = {
    var completed : ListBuffer[Entity] = ListBuffer.empty
    val filteredList : ListBuffer[Entity] = ListBuffer.empty
    for entity <- EntityList do if entity.HP>0 then filteredList+=entity
    for entity <- filteredList do if CompletedBar(entity) then completed += entity
    completed = completed.sortBy(e => MaxBar(e) - e.ShowActionBar)
    completed
  }
  def CurrentTurn : Entity = {
    val completed: ListBuffer[Entity] = CompletedEntities()
    completed.head
  }
