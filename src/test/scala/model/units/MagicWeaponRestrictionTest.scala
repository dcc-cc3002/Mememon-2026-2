package cl.uchile.dcc
package model.units

import model.actions.{Heal, Thunder}
import model.usable.{Bow, Dagger, Staff, Wand}
import model.exceptions.InvalidActionException


class MagicWeaponRestrictionTest extends munit.FunSuite:
  var enemy: Option[Enemy] = None
  var knight: Option[Knight] = None

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = Some(new Enemy("Goblin", 100, 25, 10, 40))
    knight = Some(new Knight("Juan", 100, 10, 50, None, Nil))
  }

  // Partition tests
  test("A wizard with a wand can cast spells"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 30)), Nil, 100)
    assertEquals(wizard.doAction(new Thunder("Thunder"), enemy.get), true)
    assertEquals(enemy.get.health, 70)

  test("A wizard with a staff can cast spells"):
    val wizard = new WhiteWizard("Gandalf", 100, 10, 50, Some(new Staff("Staff", 10, 8, None, 20)), Nil, 100)
    knight.get.takeDamage(50)
    assertEquals(wizard.doAction(new Heal("Heal"), knight.get), true)
    assertEquals(knight.get.health, 75)

  test("A wizard without a weapon cannot cast spells"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, None, Nil, 100)
    var exceptionThrown = false
    try {
      wizard.doAction(new Thunder("Thunder"), enemy.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(enemy.get.health, 100)
    assertEquals(wizard.mana, 100)

  test("A black wizard with a common weapon cannot cast spells"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, Some(new Dagger("Dagger", 20, 4, None)), Nil, 100)
    var exceptionThrown = false
    try {
      wizard.doAction(new Thunder("Thunder"), enemy.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(enemy.get.health, 100)
    assertEquals(wizard.mana, 100)

  test("A white wizard with a common weapon cannot cast spells"):
    val wizard = new WhiteWizard("Gandalf", 100, 10, 50, Some(new Bow("Bow", 25, 6, None)), Nil, 100)
    knight.get.takeDamage(50)
    var exceptionThrown = false
    try {
      wizard.doAction(new Heal("Heal"), knight.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(knight.get.health, 50)
    assertEquals(wizard.mana, 100)
    assertEquals(wizard.mana, 100)