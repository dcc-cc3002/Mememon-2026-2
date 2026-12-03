package cl.uchile.dcc
package modelTest

import model.entities.characters.characterTypes.{BlackWizard, Knight, WhiteWizard}
import model.exceptions.DeadUnitException
import model.player.Player
import model.turnScheduler.TurnScheduler

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.enemy.Enemy
import munit.FunSuite

import scala.collection.mutable.ListBuffer

class OtherComponentsTest extends FunSuite:
  test("A new player is not defeated and has no entities or items"):
    val player = new Player("Juan")
    assert(!player.isDefeated)
    assert(player.entitiesList.isEmpty)
    assert(player.itemsList.isEmpty)

  test("The action bar ignores non-positive values"):
    val knight = new Knight(100, 10, 10)
    knight.addBar(5)
    knight.addBar(0)
    knight.addBar(-3)
    assertEquals(knight.currentActionBar, 5.0)

  test("Only entities with a full action bar are completed"):
    val scheduler = new TurnScheduler
    val fast = new Knight(100, 10, 5)
    val slow = new Knight(100, 10, 50)
    scheduler.addEntity(fast)
    scheduler.addEntity(slow)
    scheduler.addAllBars(10)
    assertEquals(scheduler.completedEntities(), List(fast))
    assertEquals(scheduler.currentTurn, fast)

  test("A dead unit exception keeps its message"):
    val ex = new DeadUnitException("The unit is dead")
    assertEquals(ex.getMessage, "The unit is dead")

  test("Wizards initialize with their respective spell actions in availableActions"):
    val ww = new WhiteWizard(100, 10, 10, 100)
    val bw = new BlackWizard(100, 10, 10, 100)
    assert(ww.availableActions.contains("Heal"))
    assert(ww.availableActions.contains("Purify"))
    assert(!ww.availableActions.contains("Thunder"))
    assert(bw.availableActions.contains("Thunder"))
    assert(bw.availableActions.contains("Meteorite"))
    assert(!bw.availableActions.contains("Heal"))

  test("Enemy does not have character item actions in availableActions"):
    val enemy = new Enemy(20, 100, 10, 10)
    assertEquals(enemy.availableActions, List("Move", "Attack"))
