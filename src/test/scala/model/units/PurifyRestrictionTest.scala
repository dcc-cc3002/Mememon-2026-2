package cl.uchile.dcc
package model.units

import model.actions.Purify
import model.exceptions.InvalidActionException
import model.panels.Panel
import model.usable.Wand

class PurifyRestrictionTest extends munit.FunSuite:
  var purify: Option[Purify] = None
  var wizard: Option[WhiteWizard] = None

  override def beforeEach(context: BeforeEach): Unit = {
    purify = Some(new Purify("Purify"))
    wizard = Some(new WhiteWizard("Gandalf", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 20)), Nil, 100))
  }

  // Partition tests
  test("An enemy can receive Purify"):
    val enemy = new Enemy("Goblin", 100, 25, 10, 40)
    assertEquals(wizard.get.doAction(purify.get, enemy), true)
    assertEquals(enemy.health, 75)

  test("A common character cannot receive Purify"):
    val knight = new Knight("Juan", 100, 10, 50, None, Nil)
    var exceptionThrown = false
    try {
      wizard.get.doAction(purify.get, knight)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(knight.health, 100)
    assertEquals(wizard.get.mana, 100)

  test("A magic character cannot receive Purify"):
    val blackWizard = new BlackWizard("Merlin", 100, 10, 50, None, Nil, 100)
    var exceptionThrown = false
    try {
      wizard.get.doAction(purify.get, blackWizard)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(blackWizard.health, 100)
    assertEquals(wizard.get.mana, 100)

  test("A panel cannot receive Purify"):
    var exceptionThrown = false
    try {
      wizard.get.doAction(purify.get, new Panel(0, 0, Nil))
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(wizard.get.mana, 100)