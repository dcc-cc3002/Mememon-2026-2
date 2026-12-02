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
  val MyMove: Move = new Move
  var MyMap: PanelMap = null
  var Center: Panel = null
  var MyKnight: Knight = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyMap = new PanelMap(3, 3)
    Center = MyMap.ShowPanel(1, 1)
    MyKnight = new Knight(100, 10, 10)
    Place(MyKnight, Center)
  }

  def Place(entity: Entity, panel: Panel): Unit = {
    panel.addEntity(entity)
    entity.CurrentPosition = Some(panel)
  }

  test("A panel keeps the entities added to it"){
    val MyPanel = new Panel(5, 5)
    val MyEnemy = new Enemy(10, 100, 0, 10)
    MyPanel.addEntity(MyEnemy)
    assertEquals(MyPanel.ShowEntities, List(MyEnemy))
    MyPanel.removeEntity(MyEnemy)
    assertEquals(MyPanel.ShowEntities, List())
  }

  test("A unit can move to every neighbor panel"){
    val North = MyMap.ShowPanel(1, 2)
    val East = MyMap.ShowPanel(2, 1)
    MyKnight.doAction(MyMove, North)
    assertEquals(MyKnight.CurrentPosition, Some(North))
    assertEquals(North.ShowEntities, List(MyKnight))
    assertEquals(Center.ShowEntities, List())
    MyKnight.doAction(MyMove, Center)
    assertEquals(MyKnight.CurrentPosition, Some(Center))
    MyKnight.doAction(MyMove, East)
    assertEquals(MyKnight.CurrentPosition, Some(East))
    MyKnight.doAction(MyMove, Center)
    assertEquals(MyKnight.CurrentPosition, Some(Center))
  }

  test("A unit cannot move to a panel that is not a neighbor"){
    intercept[InvalidPanelToMove] { MyKnight.doAction(MyMove, MyMap.ShowPanel(0, 0)) }
    intercept[InvalidPanelToMove] { MyKnight.doAction(MyMove, Center) }
    assertEquals(MyKnight.CurrentPosition, Some(Center))
  }

  test("A unit without a position cannot move"){
    val LostKnight = new Knight(100, 10, 10)
    intercept[InvalidPanelToMove] { LostKnight.doAction(MyMove, Center) }
  }

  test("Every kind of unit can move"){
    val Units: List[Entity] = List(
      new Thief(100, 10, 10), new Archer(100, 10, 10), new WhiteWizard(100, 10, 10, 100),
      new BlackWizard(100, 10, 10, 100), new Enemy(10, 100, 10, 10)
    )
    val West = MyMap.ShowPanel(0, 1)
    for unit <- Units do {
      Place(unit, Center)
      unit.doAction(MyMove, West)
      assertEquals(unit.CurrentPosition, Some(West))
    }
    assertEquals(West.ShowEntities, Units)
  }
