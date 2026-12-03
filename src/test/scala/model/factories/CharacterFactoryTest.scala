package cl.uchile.dcc
package model.factories

import model.actions.{Heal, Thunder}
import model.exceptions.InvalidActionException
import model.units.{Character, Enemy, Knight}

class CharacterFactoryTest extends munit.FunSuite:
  var enemy: Option[Enemy] = None
  var ally: Option[Knight] = None

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = Some(new Enemy("Goblin", 500, 0, 10, 40))
    ally = Some(new Knight("Juan", 500, 10, 50, None, Nil))
    ally.get.takeDamage(100)
  }

  // Returns which types of weapons the character can equip: sword, dagger, bow, wand and staff
  // Auxiliar
  def equippableWeapons(character: Character): List[Boolean] =
    List(character.canEquipSword, character.canEquipDagger, character.canEquipBow,
      character.canEquipWand, character.canEquipStaff)

  //Tries to cast the spell and returns true in case an InvalidActionException occurs
  // Auxiliar
  def throwsWhenCasting(spell: () => Boolean): Boolean = {
    var exceptionThrown = false
    try {
      spell()
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    exceptionThrown
  }

  // Partition tests
  test("KnightFactory creates knights with its default values"):
    val knight = new KnightFactory().make()
    assertEquals(knight.name, "Knight")
    assertEquals(knight.maxHealth, 120)
    assertEquals(knight.defense, 20)
    assertEquals(knight.weight, 40)
    assertEquals(equippableWeapons(knight), List(true, true, true, false, false))

  test("ArcherFactory creates archers with its default values"):
    val archer = new ArcherFactory().make()
    assertEquals(archer.name, "Archer")
    assertEquals(archer.maxHealth, 100)
    assertEquals(archer.defense, 12)
    assertEquals(archer.weight, 25)
    assertEquals(equippableWeapons(archer), List(true, false, true, true, false))

  test("ThiefFactory creates thieves with its default values"):
    val thief = new ThiefFactory().make()
    assertEquals(thief.name, "Thief")
    assertEquals(thief.maxHealth, 90)
    assertEquals(thief.defense, 10)
    assertEquals(thief.weight, 20)
    assertEquals(equippableWeapons(thief), List(true, true, false, false, false))

  test("BlackWizardFactory creates black wizards with its default values"):
    val wizard = new BlackWizardFactory().make()
    assertEquals(wizard.name, "Black wizard")
    assertEquals(wizard.maxHealth, 80)
    assertEquals(wizard.defense, 8)
    assertEquals(wizard.weight, 30)
    assertEquals(equippableWeapons(wizard), List(false, true, false, true, true))
    assertEquals(wizard.actions.map(_.name).contains("Thunder"), true)

  test("WhiteWizardFactory creates white wizards with its default values"):
    val wizard = new WhiteWizardFactory().make()
    assertEquals(wizard.name, "White wizard")
    assertEquals(wizard.maxHealth, 85)
    assertEquals(wizard.defense, 8)
    assertEquals(wizard.weight, 30)
    assertEquals(equippableWeapons(wizard), List(false, false, true, true, true))
    assertEquals(wizard.actions.map(_.name).contains("Heal"), true)

  test("A character created by a factory has no weapon and an empty inventory by default"):
    val thief = new ThiefFactory().make()
    assertEquals(thief.weapon, None)
    assertEquals(thief.utilities, Nil)

  test("A character created by a factory starts with its maximum health"):
    val archer = new ArcherFactory().make()
    assertEquals(archer.health, archer.maxHealth)

  test("Changing the values of a factory changes the next characters it creates"):
    val factory = new KnightFactory()
    factory.name = "Rey Arturo"
    factory.health = 200
    factory.defense = 30
    factory.weight = 60
    val knight = factory.make()
    assertEquals(knight.name, "Rey Arturo")
    assertEquals(knight.maxHealth, 200)
    assertEquals(knight.defense, 30)
    assertEquals(knight.weight, 60)

  test("A character created by a factory has the inventory of the factory"):
    val sword = new SwordFactory().make()
    val potion = new HealingPotionFactory().make()
    val factory = new KnightFactory()
    factory.utilities = List(sword, potion)
    val knight = factory.make()
    assertEquals(knight.utilities, List(sword, potion))
    assertEquals(knight.equip(sword), true)
    assertEquals(knight.weapon, Some(sword))

  test("The mana of a black wizard factory is the mana of the black wizards it creates"):
    val wand = new WandFactory().make()
    val factory = new BlackWizardFactory()
    factory.mana = 20
    factory.utilities = List(wand)
    val wizard = factory.make()
    wizard.equip(wand)
    assertEquals(wizard.doAction(new Thunder("Thunder"), enemy.get), true)
    assertEquals(throwsWhenCasting(() => wizard.doAction(new Thunder("Thunder"), enemy.get)), true)

  test("The mana of a white wizard factory is the mana of the white wizards it creates"):
    val staff = new StaffFactory().make()
    val factory = new WhiteWizardFactory()
    factory.mana = 15
    factory.utilities = List(staff)
    val wizard = factory.make()
    wizard.equip(staff)
    assertEquals(wizard.doAction(new Heal("Heal"), ally.get), true)
    assertEquals(throwsWhenCasting(() => wizard.doAction(new Heal("Heal"), ally.get)), true)

  // Edge case tests
  test("A factory creates a new character every time"):
    val factory = new ArcherFactory()
    val first = factory.make()
    val second = factory.make()
    assertEquals(first eq second, false)

  test("A black wizard created by a factory has 100 mana by default"):
    val wand = new WandFactory().make()
    val factory = new BlackWizardFactory()
    factory.utilities = List(wand)
    val wizard = factory.make()
    wizard.equip(wand)
    for (_ <- 1 to 5) {
      assertEquals(wizard.doAction(new Thunder("Thunder"), enemy.get), true)
    }
    assertEquals(throwsWhenCasting(() => wizard.doAction(new Thunder("Thunder"), enemy.get)), true)

  test("A common character created by a factory cannot drink magic potions"):
    val knight = new KnightFactory().make()
    assertEquals(knight.drinkManaPotion(), false)
    assertEquals(new BlackWizardFactory().make().drinkManaPotion(), true)