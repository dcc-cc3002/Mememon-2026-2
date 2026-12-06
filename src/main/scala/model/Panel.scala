package cl.uchile.dcc
package model

import cl.uchile.dcc.model.actions.{Action, Move}
import cl.uchile.dcc.model.units.gameUnit
import scala.collection.mutable
import cl.uchile.dcc.model.Target
import model.spells.Spell

/**Units are placed here (is basically a "tablero")
 * @param rows are the number of rows on the panel
 * @param columns are the number of columns on the panel
 * @constructor creates an empty panel
 * @throws IllegalArgumentException if rows or collumns are not positive
*/

class Panel(val rows: Int = 10, 
            val columns: Int = 10) extends Target {
  require(rows>0)
  require(columns>0)
  
  private val positions: mutable.Map[gameUnit, (Int, Int)] = mutable.Map()
  def allUnits: List[gameUnit] = positions.keys.toList
  def addUnit(unit: gameUnit, row: Int, column: Int): scala.Unit = {
    if (!isValidPosition(row, column)) {
      throw new IllegalArgumentException("Posición inválida")
    }
    if (positions.values.exists (_ == (row, column))) {
      throw new IllegalArgumentException("Posición ocupada")
    }
    if(positions.contains(unit)){
      throw new IllegalArgumentException("Unit ya está en el panel")
  }
    positions(unit) = (row, column)
  }
  def removeUnit(unit: gameUnit): Unit ={
    positions.remove(unit)
  }
  private def isValidPosition(row: Int, column: Int): Boolean = {
    row >= 0 && row < rows && column >=0 && column<columns
  }
  private def getPosition(unit: gameUnit): Option[(Int, Int)] = {
    positions.get(unit)
  }
  def positionOf(unit: gameUnit): Option[(Int, Int)] = {
    getPosition(unit)
  }

  def moveUnit(unit: gameUnit, row: Int, column: Int): Unit = {
    if(!positions.contains(unit)){
      throw new IllegalArgumentException("Unit no está en el Panel")
    }
    if(!isValidPosition(row, column)){
      throw new IllegalArgumentException("Posición inválida")
    }
    if(positions.values.exists(_ == (row, column))){
      throw new IllegalArgumentException("Posición ya ocupada")
    }
    
    val (currentRow, currentColumn) = positions(unit)
    val distance = math.abs(currentRow - row) + math.abs(currentColumn - column)
    if (distance != 1){
      throw new IllegalArgumentException ("Unit solo se puede mover en dirección adyacente")
    }
    positions(unit) = (row, column)
  }

  override def receiveMove(source: Source, row: Int, column: Int): Unit = {
    moveUnit(source.movingUnit, row, column)
  }

  override def receiveSpell(source: Source, spell: Spell): Unit = {
    spell.castOnPanel(source, this)
  }
}