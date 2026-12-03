package cl.uchile.dcc
package modelTest.mapTest

import model.actions.actionTypes.Move
import model.entities.Entity
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.InvalidPanelToMove
import model.map.{Panel, PanelMap}

import munit.FunSuite

class PanelMovementTest extends FunSuite:
  val moveAction = new Move
  var map: PanelMap = null
  var center: Panel = null
  var knight: Knight = null

  override def beforeEach(context: BeforeEach): Unit =
    map = new PanelMap(3, 3)
    center = map.panelAt(1, 1)
    knight = new Knight(100, 10, 10)
    map.placeEntity(knight, 1, 1)

  test("A panel keeps the entities added to it"):
    val panel = new Panel(5, 5)
    val enemy = new Enemy(10, 100, 0, 10)
    panel.addEntity(enemy)
    assertEquals(panel.entities, List(enemy))
    panel.removeEntity(enemy)
    assertEquals(panel.entities, List())

  test("A unit can move to every orthogonal neighbor panel"):
    val north = map.panelAt(1, 2)
    val east = map.panelAt(2, 1)
    val south = map.panelAt(1, 0)
    val west = map.panelAt(0, 1)

    knight.doAction(moveAction, north)
    assertEquals(knight.currentPosition, Some(north))
    assertEquals(north.entities, List(knight))
    assertEquals(center.entities, List())

    knight.doAction(moveAction, center)
    knight.doAction(moveAction, east)
    assertEquals(knight.currentPosition, Some(east))

    knight.doAction(moveAction, center)
    knight.doAction(moveAction, south)
    assertEquals(knight.currentPosition, Some(south))

    knight.doAction(moveAction, center)
    knight.doAction(moveAction, west)
    assertEquals(knight.currentPosition, Some(west))

  test("A unit cannot move to a diagonal, same, or distant panel"):
    intercept[InvalidPanelToMove] { knight.doAction(moveAction, map.panelAt(0, 0)) }
    intercept[InvalidPanelToMove] { knight.doAction(moveAction, center) }
    assertEquals(knight.currentPosition, Some(center))

  test("A unit without a position cannot move"):
    val unplaced = new Knight(100, 10, 10)
    intercept[InvalidPanelToMove] { unplaced.doAction(moveAction, center) }

  test("Every kind of unit can move"):
    val units: List[Entity] = List(
      new Thief(100, 10, 10),
      new Archer(100, 10, 10),
      new WhiteWizard(100, 10, 10, 100),
      new BlackWizard(100, 10, 10, 100),
      new Enemy(10, 100, 10, 10)
    )
    val west = map.panelAt(0, 1)
    for unit <- units do
      map.placeEntity(unit, 1, 1)
      unit.doAction(moveAction, west)
      assertEquals(unit.currentPosition, Some(west))
    assertEquals(west.entities, units)
