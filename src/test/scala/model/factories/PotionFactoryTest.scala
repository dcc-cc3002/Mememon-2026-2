package cl.uchile.dcc
package model.factories

import model.actions.Thunder
import model.units.{BlackWizard, Enemy, Knight}
import model.usable.Wand

class PotionFactoryTest extends munit.FunSuite:
  var knight: Option[Knight] = None
  var wizard: Option[BlackWizard] = None

  override def beforeEach(context: BeforeEach): Unit = {
    knight = Some(new Knight("Juan", 100, 20, 50, None, Nil))
    wizard = Some(new BlackWizard("Merlin", 100, 10, 50, Some(new Wand("Wand", 5, 2, None, 30)), Nil, 100))
  }

  // Partition tests
  test("HealingPotionFactory creates healing potions"):
    val potion = new HealingPotionFactory().make()
    knight.get.takeDamage(50)
    assertEquals(potion.name, "Healing potion")
    assertEquals(potion.applyTo(knight.get), true)
    assertEquals(knight.get.health, 70)

  test("FortitudePotionFactory creates fortitude potions"):
    val potion = new FortitudePotionFactory().make()
    assertEquals(potion.name, "Fortitude potion")
    assertEquals(potion.applyTo(knight.get), true)
    assertEquals(knight.get.defense, 23)

  test("ManaPotionFactory creates mana potions"):
    val potion = new ManaPotionFactory().make()
    wizard.get.doAction(new Thunder("Thunder"), new Enemy("Goblin", 100, 25, 10, 40))
    assertEquals(potion.name, "Mana potion")
    assertEquals(potion.applyTo(wizard.get), true)
    assertEquals(wizard.get.mana, 100)

  test("MagicStrengthPotionFactory creates magic strength potions"):
    val potion = new MagicStrengthPotionFactory().make()
    assertEquals(potion.name, "Magic strength potion")
    assertEquals(potion.applyTo(wizard.get), true)
    assertEquals(wizard.get.magicDamage, 45)

  test("Changing the name of a factory changes the next potions it creates"):
    val factory = new HealingPotionFactory()
    factory.name = "Elixir"
    assertEquals(factory.make().name, "Elixir")

  // Edge case tests
  test("A factory creates a new potion every time"):
    val factory = new ManaPotionFactory()
    val first = factory.make()
    val second = factory.make()
    assertEquals(first eq second, false)

  test("A magic potion created by a factory has no effect on a common character"):
    assertEquals(new ManaPotionFactory().make().applyTo(knight.get), false)
    assertEquals(new MagicStrengthPotionFactory().make().applyTo(knight.get), false)

  test("A potion created by a factory can be consumed from the inventory"):
    val potion = new HealingPotionFactory().make()
    val owner = new Knight("Diego", 100, 10, 50, None, List(potion))
    owner.takeDamage(30)
    assertEquals(owner.consume(potion), true)
    assertEquals(owner.utilities, Nil)