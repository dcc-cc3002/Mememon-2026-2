package cl.uchile.dcc
package model.actions

import model.{Source, Target}

/** moves a unit to a certain position of the panel
 * @param row is the row of destination
 * @param column is the column of destination
 * @constructor creates a move action towards a given position*/

class Move(val row: Int, val column: Int) extends Action {
  override def id: String = "move"
  override def doAction(source: Source, target: Target): Unit = {
    target.receiveMove(source, row, column)
  }
}