package cl.uchile.dcc
package controller

import model.units.{gameUnit, Character}
import model.{Target, Player}
import model.actions.Action
import scala.collection.mutable
/**
  * Controlador principal del juego.
  * En esta clase debes implementar la lógica que conecta las distintas
  * entidades de tu modelo, maneja los turnos, y ejecuta las acciones.
  */
/** Controls a match: it keeps the action bar of every unit and executes actions
 * The match ends when at least 1 player stills has alive units. In case that there are no players have it,
 *    it ends when max 1 unit is alive */
/** @param units All the units participates in the combat.
 * @param players PLayers who controll the units. It is empty by default
 * @constructor Creates a controller where every action bar starts at 0*/

class GameController(private val units: List[gameUnit],
                     private val players: List[Player] = Nil) {
  private val actionBars: mutable.Map[gameUnit, Double] =
    mutable.Map.from(units.map(unit => unit -> 0.0))
    
  private var currentUnit: Option[gameUnit] = None
  def getCurrentUnit: Option[gameUnit] = currentUnit
  private def getActionBar(unit: gameUnit): Double = {
    actionBars.getOrElse(unit, 0.0)
  }
  private def maxActionBar(unit: gameUnit): Double = {
    unit match{
      case character: Character => character.maxActionBar
      case _ => unit.maxActionBar
    }
  }

  /** It's a unit's turn
   * the action bars of the living units grow until some are full, and then it's the turn of
   *      the one with the largest excess
   * @return THe unit that has the current turn, or "None" if there is no unit alive*/

  def nextTurn(): Option[gameUnit] ={
    if (currentUnit.nonEmpty){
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
      aliveUnits.foreach{ unit =>
        actionBars(unit) += 1.0
      }
      readyUnits = aliveUnits.filter{unit =>
        getActionBar(unit) >= maxActionBar(unit)
      }
    }
    currentUnit = Some(
      readyUnits.maxBy{ unit =>
        getActionBar(unit) - maxActionBar(unit)
      }
    )
    currentUnit
  }

  private def finishTurn(): Unit = {
    currentUnit.foreach(unit => actionBars(unit) = 0.0)
    currentUnit = None
  }

    /** /*Now the unit with the current turn execute an action, only ending the turn if that action succeeds
     * @param action is the action to execute
     *  @param target is the target that recieves the action
     *  @throws IllegalArgumentException if no unit has the turn
     */*/

  def executeAction(action: Action, target: Target): Unit = {
    val unit = currentUnit.getOrElse {
      throw new IllegalArgumentException("No hay unit activo")
    }
    if (!unit.actions.exists(_.id == action.id)) {
      throw new IllegalArgumentException("El unit no puede realizar esta acción")
    }
    action.doAction(unit, target)
    finishTurn()
  }
  
  private def isCombatFinished: Boolean = {
    if (players.nonEmpty){
      players.count(player => !player.isDefeated) <= 1
    } else {
      units.count(unit => !unit.isDefeated) <= 1
    }
  }
  
  def winner: Option[Player] = {
    if(players.isEmpty || !isCombatFinished){
      None
    } else {
      val alivePlayers = players.filterNot(_.isDefeated)
      if(alivePlayers.size == 1){
        Some(alivePlayers.head)
      } else {
        None
      }
    }
  }
}
