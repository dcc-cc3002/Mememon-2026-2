package cl.uchile.dcc

import model.turnScheduler.TurnScheduler

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.exceptions.{DeadUnitException, InvalidInput}
import cl.uchile.dcc.model.interactions.{Source, Target}
import cl.uchile.dcc.model.patronObserver.{Observer, Subject}

import scala.collection.mutable.ListBuffer

class GameController extends Observer[String]:
  private var scheduler: TurnScheduler = new TurnScheduler

  private var currentEntity: Option[Entity] = None
  private var nextEntity: Option[Entity] = None

  def GetNextTurn(gameVelocity:Int): Unit = {
    currentEntity match {
      case Some(e) => e.ResetBar()
      case None =>
    }
    currentEntity = nextEntity
    if scheduler.ShowEntityList.nonEmpty then
      while scheduler.CompletedEntities().isEmpty do scheduler.AddAllBars(gameVelocity)
      nextEntity= Some(scheduler.CurrentTurn)
  }

  def addEntity(entity: Entity): Unit =
    scheduler.AddEntity(entity)

  def AvailableActions(entity:Entity) : ListBuffer[String] = entity.AvailableActions

  def executeAction(action:Action,source:Source,target:Target) : Unit =
    try source.doAction(action,target)
    catch
      case e1 : Exception => println(e1.getMessage)

  def resetGame() : Unit =
    scheduler = new TurnScheduler
    currentEntity = None
    nextEntity = None

  override def update(subject: Subject[String], response: String): Unit =
    println(response)
