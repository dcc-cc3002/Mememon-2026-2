package cl.uchile.dcc
package model.usable

import model.exceptions.InvalidActionException
import model.units.{BlackWizard, Knight, WhiteWizard}
import model.actions.{Attack, ConsumePotion, EquipWeapon, Heal, Meteor, Move, Purify, Thunder}

class UsableTargetTest extends munit.FunSuite:
  var sword: Option[Weapon] = None
  var potion: Option[Potion] = None
  var knight: Option[Knight] = None

  override def beforeEach(context: BeforeEach): Unit = {
    sword = Some(new Sword("Sword", 30, 10, None))
    potion = Some(new HealingPotion("Healing"))
    knight = Some(new Knight("Juan", 100, 10, 50, Some(new Sword("Excalibur", 30, 10, None)), List(sword.get, potion.get)))
  }

  // Tests for weapons as targets
  test("A weapon receives the EquipWeapon action"):
    assertEquals(knight.get.doAction(new EquipWeapon("Equip weapon", List(sword.get)), sword.get), true)
    assertEquals(knight.get.weapon, Some(sword.get))

  test("A weapon cannot be attacked"):
    assertEquals(knight.get.doAction(new Attack("Attack"), sword.get), false)

  test("A unit cannot move to a weapon"):
    assertEquals(knight.get.doAction(new Move("Move"), sword.get), false)

  test("A weapon cannot be consumed"):
    assertEquals(knight.get.doAction(new ConsumePotion("Consume potion", Nil), sword.get), false)

  test("A weapon cannot receive Thunder or Meteor"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 30)), Nil, 100)
    assertEquals(wizard.doAction(new Thunder("Thunder"), sword.get), false)
    assertEquals(wizard.doAction(new Meteor("Meteor"), sword.get), false)
    assertEquals(wizard.mana, 100)

  test("A weapon cannot be healed"):
    val wizard = new WhiteWizard("Gandalf", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 20)), Nil, 100)
    var exceptionThrown = false
    try {
      wizard.doAction(new Heal("Heal"), sword.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(wizard.mana, 100)

  // Tests for potions as targets
  test("A potion receives the ConsumePotion action"):
    knight.get.takeDamage(50)
    assertEquals(knight.get.doAction(new ConsumePotion("Consume potion", List(potion.get)), potion.get), true)
    assertEquals(knight.get.health, 70)

  test("A potion cannot be equipped"):
    assertEquals(knight.get.doAction(new EquipWeapon("Equip weapon", Nil), potion.get), false)

  test("A potion cannot be purified"):
    val wizard = new WhiteWizard("Gandalf", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 20)), Nil, 100)
    var exceptionThrown = false
    try {
      wizard.doAction(new Purify("Purify"), potion.get)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(wizard.mana, 100)