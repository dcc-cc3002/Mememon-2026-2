package cl.uchile.dcc

import cl.uchile.dcc.model.actions.actionTypes.{Attack, EquipWeapon}
import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, Knight}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.items.weapons.weaponType.{Sword, Wand}
import cl.uchile.dcc.model.player.Player
import cl.uchile.dcc.model.turnScheduler.TurnScheduler
import munit.FunSuite

import scala.util.Random


class ControllerTest extends FunSuite {
  var controller: GameController = null

  override def beforeEach(context: BeforeEach): Unit =
    controller = new GameController

  test("addEntity and getNextTurn advance turns properly"):
    val fast = new Knight(100, 10, 10)
    val slow = new Knight(100, 10, 15)
    controller.addEntity(fast)
    controller.addEntity(slow)

    controller.getNextTurn(10)
    assertEquals(controller.currentEntity, None)
    assertEquals(controller.nextEntity, Some(fast))
    assertEquals(fast.currentActionBar, 10.0)

    controller.getNextTurn(10)
    assertEquals(controller.currentEntity, Some(fast))
    assertEquals(controller.nextEntity, Some(slow))
    assertEquals(fast.currentActionBar, 10.0)
    assertEquals(slow.currentActionBar, 20.0)

  test("getNextTurn does not loop infinitely when there are no entities"):
    controller.getNextTurn(10)
    assertEquals(controller.currentEntity, None)
    assertEquals(controller.nextEntity, None)

  test("availableActions returns the available actions of the entity"):
    val knight = new Knight(100, 10, 10)
    val actions = controller.availableActions(knight)
    assertEquals(actions, knight.availableActions)
    assert(actions.contains("Attack"))
    assert(actions.contains("Move"))
    assert(actions.contains("EquipWeapon"))

  test("executeAction captures exceptions and records lastError without crashing"):
    val attacker = new Knight(100, 20, 10)
    val target = new Knight(100, 10, 10)
    val attack = new Attack

    val failed = controller.executeAction(attack, attacker, target)
    assert(!failed)
    assert(controller.lastError.isDefined)

    attacker.doAction(new EquipWeapon, new Sword(30, 5, Some(attacker)))
    val succeeded = controller.executeAction(attack, attacker, target)
    assert(succeeded)
    assertEquals(controller.lastError, None)
    assertEquals(target.hp, 80)

  test("resetGame clears scheduler, players, map, and game-over flags"):
    val knight = new Knight(100, 10, 10)

    controller.addEntity(knight)
    controller.getNextTurn(10)

    controller.resetGame()
    assertEquals(knight.currentActionBar, 0.0)

    controller.getNextTurn(10)
    assertEquals(controller.currentEntity, None)
    assertEquals(controller.nextEntity, None)
    assertEquals(knight.currentActionBar, 0.0)

  test("Observer pattern notifies GameController immediately when a player's entire team is defeated"):
    val p1 = new Player("Alice")
    val p2 = new Player("Bob")
    val hero = new BlackWizard(100, 0, 10, 100)
    val enemy = new Enemy(10, 40, 0, 10)
    p1.summon(hero)
    p2.summon(enemy)

    controller.registerPlayer(p1, isFirstPlayer = true)
    controller.registerPlayer(p2, isFirstPlayer = false)

    assert(!controller.isGameOver)
    assertEquals(controller.gameOverMessage, None)

    hero.doAction(new EquipWeapon, new Wand(20, 5, Some(hero), 50))
    hero.doAction(new Attack, enemy)
    assert(!controller.isGameOver)

    hero.doAction(new Attack, enemy)
    assertEquals(enemy.hp, 0)
    assert(p2.isDefeated)
    assert(controller.isGameOver)
    assert(controller.gameOverMessage.exists(_.contains("Bob")))

    // Once game is over, getNextTurn does not advance turns
    controller.getNextTurn(10)
    assertEquals(controller.currentEntity, None)

  test("init creates two players, map, random units, and random items via factories"):
    controller.init(mapWidth = 6, mapHeight = 6, random = new Random(42))
    assert(controller.player1.isDefined)
    assert(controller.player2.isDefined)
    assert(controller.gameMap.isDefined)

    val p1 = controller.player1.get
    val p2 = controller.player2.get
    assert(p1.entitiesList.nonEmpty)
    assert(p2.entitiesList.nonEmpty)
    assert(p1.itemsList.nonEmpty)
    assert(p2.itemsList.nonEmpty)
    assert(!controller.isGameOver)
    assert(p1.entitiesList.forall(_.currentPosition.isDefined))
    assert(p2.entitiesList.forall(_.currentPosition.isDefined))
}