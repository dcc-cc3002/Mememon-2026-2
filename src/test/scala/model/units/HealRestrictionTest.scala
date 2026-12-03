package cl.uchile.dcc
package model.units

import model.actions.Heal
import model.panels.Panel
import model.exceptions.InvalidActionException
import model.usable.Wand

class HealRestrictionTest extends munit.FunSuite:
  var heal: Option[Heal] = None
  var wizard: Option[WhiteWizard] = None

  override def beforeEach(context: BeforeEach): Unit = {
    heal = Some(new Heal("Heal"))
    wizard = Some(new WhiteWizard("Gandalf", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 20)), Nil, 100))
  }

  // Partition tests
  test("A common character can receive Heal"):
    val knight = new Knight("Juan", 100, 10, 50, None, Nil)
    knight.takeDamage(50)
    assertEquals(wizard.get.doAction(heal.get, knight), true)
    assertEquals(knight.health, 75)

  test("A magic character can receive Heal"):
    val blackWizard = new BlackWizard("Merlin", 100, 10, 50, None, Nil, 100)
    blackWizard.takeDamage(50)
    assertEquals(wizard.get.doAction(heal.get, blackWizard), true)
    assertEquals(blackWizard.health, 75)

  test("An enemy cannot receive Heal"):
    val enemy = new Enemy("Goblin", 100, 25, 10, 40)
    enemy.takeDamage(50)
    var exceptionThrown = false
    try {
      wizard.get.doAction(heal.get, enemy)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(enemy.health, 50)
    assertEquals(wizard.get.mana, 100)

  test("A panel cannot receive Heal"):
    var exceptionThrown = false
    try {
      wizard.get.doAction(heal.get, new Panel(0, 0, Nil))
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(wizard.get.mana, 100)
