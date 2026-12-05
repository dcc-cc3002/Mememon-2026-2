package cl.uchile.dcc
package controller

import model.units.{Unit, Character}
import model.Target
import model.actions.Action
/**
  * Controlador principal del juego.
  * En esta clase debes implementar la lógica que conecta las distintas
  * entidades de tu modelo, maneja los turnos, y ejecuta las acciones.
  */
class GameController(private val units: List[Unit]) {
  private val actionBars: mutable.Map[Unit,Double] =
    mutable.Map.from(units.map(unit => unit -> 0.0))
    
  private var currentUnit: Option[Unit] = None
  def getCurrentUnit: Option[Unit] = currentUnit
  def getActionBar(unit: Unit): Double = {
    actionBars.getOrElse(unit, 0.0)
  }
  def maxActionBar(unit: Unit): Double = {
    unit match{
      case character: Character =>
        character.equippedWeapon match{
          case Some(weapon) =>
            unit.weight + weapon.weight*0.5
          case None =>
            unit.weight.toDouble
        }
      case _ =>
        unit.weight.toDouble
    }
  }
  def nextTurn(): Option[Unit] ={
    if(currentUnit.nonEmpty){
      return currentUnit
    }
    val aliveUnits = units.filterNot(_.isDefeated)
    if(aliveUnits.isEmpty){
      return None
    }
    var readyUnits = aliveUnits.filter { unit =>
      getActionBar(unit) >= maxActionBar(unit)
    }
    while(readyUnits.isEmpty){
      aliveUnits.foreach { unit =>
        actionBars(unit) = getActionBar(unit) +1
      }
      readyUnits = aliveUnits.filter{ unit =>
        getActionBar(unit) >= maxActionBar(unit)
      }
    }
    val selected = readyUnits.maxBy {unit =>
      getActionBar(unit - maxActionBar(unit))
    }
    currentUnit = Some(selected)
    currentUnit
  }

  def finishTurn(): scala.Unit = {
    currentUnit.foreach { unit =>
      actionBars(unit) = 0.0
    }
    currentUnit = None
  }
  def executeAction(action: Action, target: Target): scala.Unit ={
    val unit = currentUnit.getOrElse{
      throw new IllegalArgumentException("No hay unit activo")
    }
    unit.executeAction(action, target)
    finishTurn()
  }
  
  def isCombatFinished: Boolean = {
    units.forall(_.isDefeated)
  }
}
