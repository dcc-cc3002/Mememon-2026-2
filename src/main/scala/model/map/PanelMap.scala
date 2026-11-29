package cl.uchile.dcc
package model.map

import scala.collection.mutable

class PanelMap(val MaxX: Int, val MaxY: Int):
  private val Panels: Map[(Int, Int), Panel] = (
    for {
      x <- 0 until MaxX
      y <- 0 until MaxY
    } yield (x, y) -> new Panel(x, y)
    ).toMap
  
  def ShowPanels : Map[(Int, Int),Panel] = Panels

  private def initializeNeighborhood(): Unit = {
    for (((x, y), panel) <- Panels) {
      panel.North = Panels.get((x, y + 1))
      panel.South = Panels.get((x, y - 1))
      panel.West = Panels.get((x - 1, y))
      panel.East = Panels.get((x + 1, y))
    }
  }
  initializeNeighborhood()
  
  

