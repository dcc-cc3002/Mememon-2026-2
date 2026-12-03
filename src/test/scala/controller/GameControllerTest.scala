package cl.uchile.dcc
package controller

import model.actions.{Attack, Thunder}
import model.units.{BlackWizard, Enemy, Knight, WhiteWizard}
import model.usable.Sword
import model.observers.CountingObserver
import model.players.{Player, PlayerContract}
import model.factories.{BowFactory, HealingPotionFactory, ManaPotionFactory, StaffFactory, SwordFactory, KnightFactory, WhiteWizardFactory}
import scala.util.Random


class GameControllerTest extends munit.FunSuite:
  var controller: Option[GameController] = None
  var knight: Option[Knight] = None
  var enemy: Option[Enemy] = None

  override def beforeEach(context: BeforeEach): Unit = {
    controller = Some(new GameController())
    knight = Some(new Knight("Juan", 100, 10, 10, Some(new Sword("Sword", 30, 10, None)), Nil))
    enemy = Some(new Enemy("Goblin", 100, 25, 10, 25))
    controller.get.addUnit(knight.get)
    controller.get.addUnit(enemy.get)
  }

  test("addUnit adds the units to the combat"):
    assertEquals(controller.get.units, List(knight.get, enemy.get))

  test("removeUnit takes a unit out of the combat"):
    controller.get.removeUnit(enemy.get)
    assertEquals(controller.get.units, List(knight.get))

  test("No unit has the turn when the game starts"):
    assertEquals(controller.get.currentUnit, None)

  test("nextTurn gives the turn to the first unit that fills its action bar"):
    assertEquals(controller.get.nextTurn(), Some(knight.get))
    assertEquals(controller.get.currentUnit, Some(knight.get))

  test("nextTurn without units does not give the turn to anyone"):
    assertEquals(new GameController().nextTurn(), None)

  test("An enemy can attack and move"):
    assertEquals(controller.get.availableActions(enemy.get).map(_.name), List("Attack", "Move"))

  test("A common character can also equip weapons and consume potions"):
    assertEquals(controller.get.availableActions(knight.get).map(_.name),
      List("Attack", "Move", "Equip weapon", "Consume potion"))

  test("A black wizard can also cast Thunder and Meteor"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, None, Nil, 100)
    assertEquals(controller.get.availableActions(wizard).map(_.name),
      List("Attack", "Move", "Equip weapon", "Consume potion", "Thunder", "Meteor"))

  test("A white wizard can also cast Heal and Purify"):
    val wizard = new WhiteWizard("Gandalf", 100, 10, 50, None, Nil, 100)
    assertEquals(controller.get.availableActions(wizard).map(_.name),
      List("Attack", "Move", "Equip weapon", "Consume potion", "Heal", "Purify"))

  test("A successful action ends the turn and adds one to the turn count"):
    controller.get.nextTurn()
    assertEquals(controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get), true)
    assertEquals(controller.get.currentUnit, None)
    assertEquals(controller.get.turnCount, 1)

  test("A failed action does not change the turn"):
    controller.get.nextTurn()
    assertEquals(controller.get.executeAction(new Thunder("Trueno de Thor"), enemy.get), false)
    assertEquals(controller.get.currentUnit, Some(knight.get))
    assertEquals(controller.get.turnCount, 0)

  test("executeAction fails when no unit has the turn"):
    assertEquals(controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get), false)

  test("resetGame leaves no unit with the turn and the turn count in 0"):
    controller.get.nextTurn()
    controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get)
    controller.get.resetGame()
    assertEquals(controller.get.currentUnit, None)
    assertEquals(controller.get.turnCount, 0)

  test("resetGame keeps the units in combat"):
    controller.get.resetGame()
    assertEquals(controller.get.units, List(knight.get, enemy.get))



  //Tests for the errors of the actions
  test("An action that throws an exception does not stop the game"):
    controller.get.nextTurn()
    enemy.get.takeDamage(100)
    assertEquals(controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get), false)
    assertEquals(controller.get.currentUnit, Some(knight.get))
    assertEquals(controller.get.turnCount, 0)

  test("There is no error after a successful action"):
    controller.get.nextTurn()
    controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get)
    assertEquals(controller.get.lastError, None)


  // Tests for the end of the game
  test("addPlayer adds the units of the player to the combat"):
    val gameController = new GameController()
    gameController.addPlayer(new Player(List(knight.get, enemy.get)))
    assertEquals(gameController.units, List(knight.get, enemy.get))

  test("addPlayer subscribes the player to its units"):
    val player = new Player(List(enemy.get))
    val observer = new CountingObserver[PlayerContract]
    player.attach(observer)
    controller.get.addPlayer(player)
    enemy.get.takeDamage(100)
    assertEquals(observer.notifications, 1)

  test("The game is not over when it starts"):
    controller.get.addPlayer(new Player(List(knight.get)))
    controller.get.addPlayer(new Player(List(enemy.get)))
    assertEquals(controller.get.isGameOver, false)
    assertEquals(controller.get.gameOverMessage, None)

  test("The controller is notified when all the units of a player are defeated"):
    controller.get.addPlayer(new Player(List(knight.get)))
    controller.get.addPlayer(new Player(List(enemy.get)))
    enemy.get.takeDamage(80)
    controller.get.nextTurn()
    assertEquals(controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get), true)
    assertEquals(controller.get.isGameOver, true)
    assertEquals(controller.get.gameOverMessage,
      Some("The game is over: one of the players has run out of units"))

  test("The game is not over while a player has a unit alive"):
    val otherEnemy = new Enemy("Malo", 100, 25, 10, 40)
    controller.get.addPlayer(new Player(List(knight.get)))
    controller.get.addPlayer(new Player(List(enemy.get, otherEnemy)))
    enemy.get.takeDamage(100)
    assertEquals(controller.get.isGameOver, false)
    assertEquals(controller.get.gameOverMessage, None)

  test("No action can be executed after the game is over"):
    controller.get.addPlayer(new Player(List(knight.get)))
    controller.get.addPlayer(new Player(List(enemy.get)))
    enemy.get.takeDamage(100)
    controller.get.nextTurn()
    assertEquals(controller.get.executeAction(new Attack("Ataque superpoderoso"), knight.get), false)
    assertEquals(controller.get.turnCount, 0)

  test("The message of the end of the game is different from the message of an error"):
    controller.get.addPlayer(new Player(List(knight.get)))
    controller.get.addPlayer(new Player(List(enemy.get)))
    enemy.get.takeDamage(80)
    controller.get.nextTurn()
    controller.get.executeAction(new Attack("Ataque superpoderoso"), enemy.get)
    assertEquals(controller.get.lastError, None)
    assertEquals(controller.get.gameOverMessage.isDefined, true)

  test("The game ends when the player of the characters is defeated too"):
    controller.get.addPlayer(new Player(List(knight.get)))
    controller.get.addPlayer(new Player(List(enemy.get)))
    knight.get.takeDamage(100)
    assertEquals(controller.get.isGameOver, true)


  // Tests for the controller as the client of the weapon and potion factories
  test("createWeapon creates a weapon with the values of the factory"):
    val weapon = controller.get.createWeapon(new SwordFactory())
    assertEquals(weapon.name, "Sword")
    assertEquals(weapon.attack, 30)
    assertEquals(weapon.weight, 10)
    assertEquals(weapon.owner, None)

  test("createWeapon creates the type of weapon of the factory"):
    val bow = controller.get.createWeapon(new BowFactory())
    val staff = controller.get.createWeapon(new StaffFactory())
    assertEquals(bow.isEquippableBy(knight.get), true)
    assertEquals(staff.isEquippableBy(knight.get), false)
    assertEquals(staff.canCastSpells, true)

  test("createWeapon uses the current values of the factory"):
    val factory = new SwordFactory()
    factory.name = "Excalibur la poderosa"
    factory.attack = 50
    val weapon = controller.get.createWeapon(factory)
    assertEquals(weapon.name, "Excalibur la poderosa")
    assertEquals(weapon.attack, 50)

  test("createPotion creates a potion with the values of the factory"):
    val potion = controller.get.createPotion(new HealingPotionFactory())
    knight.get.takeDamage(50)
    assertEquals(potion.name, "Healing potion")
    assertEquals(potion.applyTo(knight.get), true)
    assertEquals(knight.get.health, 70)

  test("createPotion uses the current values of the factory"):
    val factory = new ManaPotionFactory()
    factory.name = "Blue Label elixir"
    assertEquals(controller.get.createPotion(factory).name, "Blue Label elixir")

  // Edge case tests
  test("createWeapon creates a new weapon every time"):
    val factory = new SwordFactory()
    val first = controller.get.createWeapon(factory)
    val second = controller.get.createWeapon(factory)
    assertEquals(first eq second, false)

  test("createPotion creates a new potion every time"):
    val factory = new HealingPotionFactory()
    val first = controller.get.createPotion(factory)
    val second = controller.get.createPotion(factory)
    assertEquals(first eq second, false)

  test("A weapon created by the controller can be equipped by a character"):
    val sword = controller.get.createWeapon(new SwordFactory())
    val owner = new Knight("Diego", 100, 10, 50, None, List(sword))
    assertEquals(owner.equip(sword), true)
    assertEquals(sword.owner, Some(owner))


  // Tests for the controller as the client of the character factories
  test("createCharacter creates a character with the values of the factory"):
    val character = controller.get.createCharacter(new KnightFactory())
    assertEquals(character.name, "Knight")
    assertEquals(character.maxHealth, 120)
    assertEquals(character.defense, 20)
    assertEquals(character.weight, 40)
    assertEquals(character.weapon, None)

  test("createCharacter creates the class of character of the factory"):
    val wizard = controller.get.createCharacter(new WhiteWizardFactory())
    assertEquals(wizard.canEquipStaff, true)
    assertEquals(wizard.canEquipSword, false)
    assertEquals(wizard.actions.map(_.name).contains("Heal"), true)

  test("createCharacter uses the current values of the factory"):
    val factory = new KnightFactory()
    val sword = controller.get.createWeapon(new SwordFactory())
    factory.name = "Arturo el rey"
    factory.health = 200
    factory.utilities = List(sword)
    val character = controller.get.createCharacter(factory)
    assertEquals(character.name, "Arturo el rey")
    assertEquals(character.maxHealth, 200)
    assertEquals(character.utilities, List(sword))

  // Edge case tests
  test("createCharacter creates a new character every time"):
    val factory = new KnightFactory()
    val first = controller.get.createCharacter(factory)
    val second = controller.get.createCharacter(factory)
    assertEquals(first eq second, false)

  test("A character created by the controller can equip a weapon created by the controller"):
    val factory = new KnightFactory()
    val sword = controller.get.createWeapon(new SwordFactory())
    factory.utilities = List(sword)
    val character = controller.get.createCharacter(factory)
    assertEquals(character.equip(sword), true)
    assertEquals(sword.owner, Some(character))
  test("A character created by the controller can be added to the combat"):
    val gameController = new GameController()
    val character = gameController.createCharacter(new KnightFactory())
    gameController.addUnit(character)
    assertEquals(gameController.units, List(character))


  // Tests for the random initialization of the game
  test("initializeGame creates two players with the given number of characters"):
    val gameController = new GameController()
    gameController.initializeGame(3, new Random(1))
    assertEquals(gameController.players.size, 2)
    assertEquals(gameController.players.map(_.units.size), List(3, 3))

  test("initializeGame adds every character to the combat"):
    val gameController = new GameController()
    gameController.initializeGame(3, new Random(1))
    assertEquals(gameController.units, gameController.players.flatMap(_.units))
    assertEquals(gameController.units.size, 6)

  test("Every character created by initializeGame has a weapon equipped that it owns"):
    val gameController = new GameController()
    gameController.initializeGame(4, new Random(2))
    for (player <- gameController.players) {
      for (unit <- player.units) {
        assertEquals(unit.attackDamage > 0, true)
        assertEquals(unit.maxActionBar > unit.weight, true)
      }
    }

  test("The resources of the characters created by initializeGame are in their ranges"):
    val gameController = new GameController()
    gameController.initializeGame(10, new Random(3))
    for (unit <- gameController.units) {
      assertEquals(unit.maxHealth >= 80 && unit.maxHealth <= 120, true)
      assertEquals(unit.health, unit.maxHealth)
      assertEquals(unit.defense >= 5 && unit.defense <= 20, true)
    }

  test("The game is not over after initializeGame, and a character gets the turn"):
    val gameController = new GameController()
    gameController.initializeGame(2, new Random(4))
    assertEquals(gameController.isGameOver, false)
    assertEquals(gameController.nextTurn().isDefined, true)

  test("The game initialized by initializeGame ends when all the characters of a player are defeated"):
    val gameController = new GameController()
    gameController.initializeGame(2, new Random(5))
    for (unit <- gameController.players.head.units) {
      unit.takeDamage(unit.health)
    }
    assertEquals(gameController.isGameOver, true)

  test("initializeGame creates the same game with the same seed"):
    val first = new GameController()
    val second = new GameController()
    first.initializeGame(3, new Random(6))
    second.initializeGame(3, new Random(6))
    assertEquals(first.units.map(_.name), second.units.map(_.name))
    assertEquals(first.units.map(_.maxHealth), second.units.map(_.maxHealth))
    assertEquals(first.units.map(_.attackDamage), second.units.map(_.attackDamage))

  test("initializeGame creates different games with different seeds"):
    val first = new GameController()
    val second = new GameController()
    first.initializeGame(5, new Random(7))
    second.initializeGame(5, new Random(8))
    assertEquals(first.units.map(_.maxHealth) == second.units.map(_.maxHealth), false)

  // Edge case tests
  test("initializeGame can create players with a single character"):
    val gameController = new GameController()
    gameController.initializeGame(1, new Random(9))
    assertEquals(gameController.players.map(_.units.size), List(1, 1))

  test("addPlayer saves the players of the game in order"):
    val first = new Player(List(knight.get))
    val second = new Player(List(enemy.get))
    controller.get.addPlayer(first)
    controller.get.addPlayer(second)
    assertEquals(controller.get.players, List(first, second))