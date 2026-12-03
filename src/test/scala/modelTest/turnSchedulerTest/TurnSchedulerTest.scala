package cl.uchile.dcc
package modelTest.turnSchedulerTest

import cl.uchile.dcc.model.actions.actionTypes.EquipWeapon
import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, Knight, Thief}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.items.weapons.weaponType.Sword
import cl.uchile.dcc.model.turnScheduler.TurnScheduler
import munit.FunSuite

import scala.collection.mutable.ListBuffer

class TurnSchedulerTest extends FunSuite:
  var scheduler: TurnScheduler = null
  var knight: Knight = null
  var thief: Thief = null
  var archer: Archer = null

  override def beforeEach(context: BeforeEach): Unit =
    scheduler = new TurnScheduler
    knight = new Knight(10, 10, 10)
    thief = new Thief(20, 5, 5)
    archer = new Archer(10, 10, 8)

  test("TurnScheduler init works"):
    assertEquals(scheduler.entityList, List.empty)

  test("addEntity and deleteEntity work"):
    scheduler.addEntity(knight)
    scheduler.addEntity(thief)
    scheduler.addEntity(archer)
    assertEquals(scheduler.entityList, List(knight, thief, archer))
    scheduler.deleteEntity(archer)
    assertEquals(scheduler.entityList, List(knight, thief))

  test("maxBar computes weight + 0.5 * weaponWeight for characters and weight for enemies"):
    assertEquals(scheduler.maxBar(knight), 10.0)
    knight.doAction(new EquipWeapon, new Sword(15, 7, Some(knight)))
    assertEquals(scheduler.maxBar(knight), 13.5)

    val enemy = new Enemy(20, 50, 5, 12)
    assertEquals(scheduler.maxBar(enemy), 12.0)

  test("currentBar and resetBar work"):
    assertEquals(scheduler.currentBar(knight), 0.0)
    knight.addBar(10)
    assertEquals(scheduler.currentBar(knight), 10.0)
    scheduler.resetBar(knight)
    assertEquals(scheduler.currentBar(knight), 0.0)

  test("completedBar works"):
    scheduler.addEntity(knight)
    scheduler.addEntity(thief)
    scheduler.addEntity(archer)
    scheduler.addAllBars(8)
    assert(scheduler.completedBar(thief))
    assert(scheduler.completedBar(archer))
    assert(!scheduler.completedBar(knight))

  test("completedEntities and currentTurn order by descending surplus"):
    scheduler.addEntity(knight)
    scheduler.addEntity(thief)
    scheduler.addEntity(archer)
    scheduler.addAllBars(50)
    // Surpluses: Thief = 45, Archer = 42, Knight = 40
    assertEquals(scheduler.completedEntities(), List(thief, archer, knight))
    assertEquals(scheduler.currentTurn, thief)
