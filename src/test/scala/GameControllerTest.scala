package cl.uchile.dcc
package controller
import scala.compiletime.uninitialized
import cl.uchile.dcc.battle.TurnScheduler
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*
import munit.FunSuite

class GameControllerTest extends FunSuite {

  var controller: GameController = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized
  var attackAction: AttackAction = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController()

    // We make the knight very heavy so the enemy gets the first turn naturally
    knight = new Knight("steve", hp = 100, defense = 10, weight = 15)
    enemy = new Enemy("herobrine", initialHp = 50, defense = 5, weight = 10, attack = 20)

    attackAction = new AttackAction()

    controller.addUnit(knight)
    controller.addUnit(enemy)
  }

  test("1. Turn advances only when action is successful") {
    controller.nextTurn() // Initialize the first turn

    val initialUnit = controller.getCurrentUnit
    assertEquals(initialUnit, Some(enemy), "The lighter unit (Enemy) should play first")

    // The enemy attacks the knight (valid action -> true)
    val message = controller.executeAction("attack", knight)
    assertEquals(message, Some("Action 'attack' executed successfully."))
    assertEquals(controller.getGameOverMessage, None)

    val nextUnit = controller.getCurrentUnit
    assertNotEquals(nextUnit, initialUnit, "The turn should have advanced to the next unit after a successful action")
  }

  test("2. Turn does NOT advance if action fails") {
    controller.nextTurn() // Enemy's turn

    // The enemy tries to attack itself (friendly fire -> fails -> false)
    val message = controller.executeAction("attack", enemy)
    assertEquals(message, Some("Action 'attack' failed."))

    val currentUnit = controller.getCurrentUnit
    assertEquals(currentUnit, Some(enemy), "The turn should NOT advance because the action failed")
  }

  test("controller receives a team defeat event and returns a game-over message") {
    val winner = new Knight("winner", hp = 100, defense = 10, weight = 5)
    val sword = new Sword("sword", attackPoints = 20, weaponWeight = 2, owner = winner)
    winner.equippedWeapon = Some(sword)
    val defeated = new Enemy("defeated", initialHp = 10, defense = 0, weight = 20, attack = 1)
    val winningTeam = new Player(List(winner))
    val losingTeam = new Player(List(defeated))
    val game = new GameController()

    game.setPlayers(winningTeam, losingTeam)
    game.nextTurn()
    assertEquals(game.getCurrentUnit, Some(winner))

    val message = game.executeAction("attack", defeated)

    assertEquals(message, Some("Game finished: Player 1 wins."))
    assertEquals(game.getGameOverMessage, message)
    assertEquals(game.executeAction("attack", defeated), message)
    assertEquals(defeated.hp, 0)

    game.resetGame()
    assertEquals(game.getGameOverMessage, None)
    assertEquals(game.getCurrentUnit, None)
  }

  test("a unit defeat notifies the controller immediately") {
    val survivor = new Knight("survivor", hp = 100, defense = 10, weight = 5)
    val fallen = new Enemy("fallen", initialHp = 10, defense = 0, weight = 20, attack = 1)
    val game = new GameController()
    game.setPlayers(new Player(List(survivor)), new Player(List(fallen)))

    fallen.hp = 0

    assertEquals(game.getGameOverMessage, Some("Game finished: Player 1 wins."))
    game.nextTurn()
    assertEquals(game.getCurrentUnit, None)
  }

  test("controller reports a draw when both registered groups are defeated") {
    val first = new Knight("first", hp = 0, defense = 5, weight = 10)
    val second = new Enemy("second", initialHp = 0, defense = 5, weight = 10, attack = 10)
    val game = new GameController()

    game.setPlayers(new Player(List(first)), new Player(List(second)))

    assertEquals(game.getGameOverMessage, Some("Game finished: draw."))
    game.nextTurn()
    assertEquals(game.getCurrentUnit, None)
  }

  test("controller re-registers groups and supports the second player winning") {
    val oldFirst = new Knight("old first", hp = 100, defense = 5, weight = 10)
    val oldSecond = new Enemy("old second", initialHp = 100, defense = 5, weight = 10, attack = 5)
    val game = new GameController()
    game.setPlayers(new Player(List(oldFirst)), new Player(List(oldSecond)))

    val first = new Knight("first", hp = 100, defense = 5, weight = 10)
    val second = new Enemy("second", initialHp = 100, defense = 5, weight = 10, attack = 5)
    game.setPlayers(new Player(List(first)), new Player(List(second)))
    oldFirst.hp = 0
    assertEquals(game.getGameOverMessage, None)

    first.hp = 0
    assertEquals(game.getGameOverMessage, Some("Game finished: Player 2 wins."))
  }

  test("controller rejects using one Player as both groups") {
    val player = new Player(List(new Knight("knight", 100, 5, 10)))
    intercept[IllegalArgumentException](controller.setPlayers(player, player))
  }
}
