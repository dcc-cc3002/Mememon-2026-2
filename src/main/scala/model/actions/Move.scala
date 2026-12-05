package cl.uchile.dcc
package model.actions

import model.{Source, Target}

class Move(val row: Int, val column: Int) extends Action {
  override def id: String = "move"
  override def doAction(source: Source, target: Target): Unit = {
    target.receiveMove(source, row, column)
  }
}