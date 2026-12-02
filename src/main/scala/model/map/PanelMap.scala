package cl.uchile.dcc
package model.map

class PanelMap(val MaxX: Int, val MaxY: Int):
  private val Panels: Map[(Int, Int), Panel] = (
    for {
      x <- 0 until MaxX
      y <- 0 until MaxY
    } yield (x, y) -> new Panel(x, y)
    ).toMap
  
  def ShowPanel(x:Int,y:Int) : Option[Panel] = Panels.get(x,y)

  def updatePanel(panel:Panel) : Unit = {
    val X : Int = panel.x
    val Y : Int = panel.y
    panel.North = Panels.get((X, Y + 1))
    panel.South = Panels.get((X, Y - 1))
    panel.West = Panels.get((X - 1, Y))
    panel.East = Panels.get((X + 1, Y))
  }

  private def initializeNeighborhood(): Unit = {
    for (((x, y), panel) <- Panels) {
      panel.North = Panels.get((x, y + 1))
      panel.South = Panels.get((x, y - 1))
      panel.West = Panels.get((x - 1, y))
      panel.East = Panels.get((x + 1, y))
    }
  }
  initializeNeighborhood()
  
  

