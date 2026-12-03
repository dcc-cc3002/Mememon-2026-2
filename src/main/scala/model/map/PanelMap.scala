package cl.uchile.dcc
package model.map

/** Represents a two-dimensional rectangular grid of interconnected [[Panel]] tiles.
 *
 * @constructor Creates a grid map of dimensions `maxX` by `maxY` and wires orthogonal neighbors.
 * @param maxX The width (number of columns) of the map.
 * @param maxY The height (number of rows) of the map.
 */
class PanelMap(val maxX: Int, val maxY: Int):
  private val panels: Map[(Int, Int), Panel] = (
    for
      x <- 0 until maxX
      y <- 0 until maxY
    yield (x, y) -> new Panel(x, y)
    ).toMap

  initializeNeighborhood()

  /** Retrieves the panel located at coordinates `(x, y)`.
   *
   * @param x The horizontal coordinate (`0 <= x < maxX`).
   * @param y The vertical coordinate (`0 <= y < maxY`).
   * @return The [[Panel]] at `(x, y)`.
   */
  def panelAt(x: Int, y: Int): Panel = panels((x, y))

  /** Places an entity onto the panel at coordinates `(x, y)` and updates the entity's position.
   *
   * @param entity The entity to place.
   * @param x The horizontal coordinate.
   * @param y The vertical coordinate.
   */
  def placeEntity(entity: model.entities.Entity, x: Int, y: Int): Unit =
    val targetPanel = panelAt(x, y)
    targetPanel.addEntity(entity)
    entity.setPosition(Some(targetPanel))

  private def initializeNeighborhood(): Unit =
    for ((x, y), panel) <- panels do
      panel.setNorth(panels.get((x, y + 1)))
      panel.setSouth(panels.get((x, y - 1)))
      panel.setWest(panels.get((x - 1, y)))
      panel.setEast(panels.get((x + 1, y)))

