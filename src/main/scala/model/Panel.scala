package cl.uchile.dcc
package model

import cl.uchile.dcc.model.actions.{Action, Move}
import cl.uchile.dcc.model.units.Unit
import scala.collection.mutable
import cl.uchile.dcc.model.Target
import model.spells.Spell

class Panel(val rows: Int = 10, val columns: Int = 10) extends Target {
  private val positions: mutable.Map[Unit, (Int, Int)] = mutable.Map()
  def allUnits: List[Unit] = positions.keys.toList
  def addUnit(unit: Unit, row: Int, column: Int): scala.Unit = {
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
  def removeUnit(unit: Unit): Unit ={
    positions.remove(unit)
  }
  def isValidPosition(row: Int, column: Int): Boolean = {
    row >= 0 && row < rows && column >=0 && column<columns
  }
  def getPosition(unit: Unit): Option[(Int, Int)] = {
    positions.get(unit)
  }

  def moveUnit(unit: Unit, row: Int, column: Int): scala.Unit = {
    if(!positions.contains(unit)){
      throw new IllegalArgumentException("Unit no está en el Panel")
    }
    if(!isValidPosition(row, column)){
      throw new IllegalArgumentException("Posición inválida")
    }
    if(positions.exists {
      case (other, position) =>
        other != unit && position == (row, column)
    }) {
      throw new IllegalArgumentException ("Posición ocupada")
    }
    val (currentRow, currentColumn) = positions(unit)
    val distance = math.abs(currentRow - row) + math.abs(currentColumn - column)
    if (distance != 1){
      throw new IllegalArgumentException ("Unit solo se puede mover en dirección adyacente")
    }
    positions(unit) = (row, column)
  }

  override def receiveMove(source: Source, row: Int, column: Int): scala.Unit = {
    moveUnit(source.movingUnit, row, column)
  }

  override def receiveSpell(source: Source, spell: Spell): Unit = {
    spell.castOnPanel(source, this)
  }
}