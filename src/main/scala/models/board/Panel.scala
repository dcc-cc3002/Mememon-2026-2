package cl.uchile.dcc.models.board
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*

/** Board location that receives movement interactions.
  * @param x horizontal grid coordinate
  * @param y vertical grid coordinate
  */
class Panel(val x: Int, val y: Int) extends Target:
  /** Units currently located in this panel. */
  var units: List[Entity] = List.empty
  /** Panels that can be reached in one move. */
  var adjacentPanels: List[Panel] = List.empty
  /** Registers an adjacent panel in both directions. */
  def addAdjacent(panel: Panel): Unit =
    if !adjacentPanels.contains(panel) then adjacentPanels = panel :: adjacentPanels
    if !panel.adjacentPanels.contains(this) then panel.adjacentPanels = this :: panel.adjacentPanels
  /** Returns whether the supplied panel is adjacent. */
  def isAdjacentTo(other: Panel): Boolean = adjacentPanels.contains(other)
  /** Places a character in this panel. */
  def addUnit(character: Character): Unit =
    if !units.contains(character) then units = character :: units
    character.currentPanel = Some(this)
  /** Places an enemy in this panel. */
  def addUnit(enemy: Enemy): Unit =
    if !units.contains(enemy) then units = enemy :: units
    enemy.currentPanel = Some(this)
  /** Removes a defeated or moved unit and clears its position. */
  def removeUnit(unit: Entity): Unit =
    units = units.filterNot(_ == unit)
    unit.currentPanel = None
  /** Moves a character here after checking that this panel is adjacent. */
  override def receiveMoveFromCharacter(action: MoveAction, source: Character): Boolean =
    require(source.hp > 0, "A defeated unit cannot move.")
    require(source.currentPanel.isDefined, "The character is not currently on a panel.")
    val origin = source.currentPanel.get
    require(origin.isAdjacentTo(this), "The destination panel must be adjacent.")
    origin.removeUnit(source)
    addUnit(source)
    true
  /** Moves an enemy here after checking that this panel is adjacent. */
  override def receiveMoveFromEnemy(action: MoveAction, source: Enemy): Boolean =
    require(source.hp > 0, "A defeated unit cannot move.")
    require(source.currentPanel.isDefined, "The enemy is not currently on a panel.")
    val origin = source.currentPanel.get
    require(origin.isAdjacentTo(this), "The destination panel must be adjacent.")
    origin.removeUnit(source)
    addUnit(source)
    true

  /** Applies meteorite damage to every living unit in this panel. */
  override def receiveMeteorite(action: MeteoriteAction, source: MagicianCharacter): Boolean =
    val livingUnits = units.filter(_.hp > 0)
    livingUnits.foreach(_.receiveThunder(new ThunderAction(), source))
    units = units.filter(_.hp > 0)
    livingUnits.nonEmpty
