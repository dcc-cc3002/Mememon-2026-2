package cl.uchile.dcc
package model.units

import model.actions.Attack
import model.usable.Sword
import model.exceptions.InvalidActionException

class AttackRestrictionTest extends munit.FunSuite:
  var attack: Option[Attack] = None
  var enemy: Option[Enemy] = None

  override def beforeEach(context: BeforeEach): Unit = {
    attack = Some(new Attack("Attack"))
    enemy = Some(new Enemy("Goblin", 100, 25, 10, 40))
  }

  // Partition tests
  test("A character with a weapon can attack"):
    val knight = new Knight("Juan", 100, 10, 50, Some(new Sword("Sword", 30, 10, None)), Nil)
    assertEquals(knight.doAction(attack.get, enemy.get), true)
    assertEquals(enemy.get.health, 80)

  test("A common character without a weapon cannot attack"):
    val knight = new Knight("Juan", 100, 10, 50, None, Nil)
    var exceptionThrown = false
    try {
      knight.doAction(attack.get, enemy.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(enemy.get.health, 100)

  test("A magic character without a weapon cannot attack"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, None, Nil, 100)
    var exceptionThrown = false
    try {
      wizard.doAction(attack.get, enemy.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(enemy.get.health, 100)

  test("An enemy can attack without a weapon"):
    val knight = new Knight("Juan", 100, 10, 50, None, Nil)
    assertEquals(enemy.get.doAction(attack.get, knight), true)
    assertEquals(knight.health, 85)