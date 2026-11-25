package cl.uchile.dcc
package model.units

import model.actions.EquipWeapon
import model.exceptions.InvalidActionException
import model.usable.{Bow, Dagger, Staff, Sword, Wand, Weapon}

class EquipRestrictionTest extends munit.FunSuite:
  var sword: Option[Weapon] = None
  var dagger: Option[Weapon] = None
  var bow: Option[Weapon] = None
  var wand: Option[Weapon] = None
  var staff: Option[Weapon] = None

  override def beforeEach(context: BeforeEach): Unit = {
    sword = Some(new Sword("Sword", 30, 10, None))
    dagger = Some(new Dagger("Dagger", 20, 4, None))
    bow = Some(new Bow("Bow", 25, 6, None))
    wand = Some(new Wand("Wand", 5, 2, None, 30))
    staff = Some(new Staff("Staff", 10, 8, None, 40))
  }

  // Tries to equip the weapon and returns true in case an InvalidActionException occurs
  // Auxiliar
  def throwsWhenEquipping(character: Character, weapon: Weapon): Boolean = {
    var exceptionThrown = false
    try {
      character.doAction(new EquipWeapon("Equip weapon", List(weapon)), character)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    exceptionThrown
  }

  // Partition tests
  test("A knight cannot equip wands or staves"):
    val knight = new Knight("Juan", 100, 10, 50, None, List(wand.get, staff.get))
    assertEquals(throwsWhenEquipping(knight, wand.get), true)
    assertEquals(throwsWhenEquipping(knight, staff.get), true)
    assertEquals(knight.weapon, None)

  test("An archer cannot equip daggers or staves"):
    val archer = new Archer("Pedro", 100, 10, 50, None, List(dagger.get, staff.get))
    assertEquals(throwsWhenEquipping(archer, dagger.get), true)
    assertEquals(throwsWhenEquipping(archer, staff.get), true)
    assertEquals(archer.weapon, None)

  test("A thief cannot equip bows, wands or staves"):
    val thief = new Thief("Diego", 100, 10, 50, None, List(bow.get, wand.get, staff.get))
    assertEquals(throwsWhenEquipping(thief, bow.get), true)
    assertEquals(throwsWhenEquipping(thief, wand.get), true)
    assertEquals(throwsWhenEquipping(thief, staff.get), true)
    assertEquals(thief.weapon, None)

  test("A black wizard cannot equip swords or bows"):
    val wizard = new BlackWizard("Merlin", 100, 10, 50, None, List(sword.get, bow.get), 100)
    assertEquals(throwsWhenEquipping(wizard, sword.get), true)
    assertEquals(throwsWhenEquipping(wizard, bow.get), true)
    assertEquals(wizard.weapon, None)

  test("A white wizard cannot equip swords or daggers"):
    val wizard = new WhiteWizard("Gandalf", 100, 10, 50, None, List(sword.get, dagger.get), 100)
    assertEquals(throwsWhenEquipping(wizard, sword.get), true)
    assertEquals(throwsWhenEquipping(wizard, dagger.get), true)
    assertEquals(wizard.weapon, None)

  // Edge case tests
  test("A weapon that cannot be equipped does not replace the current one"):
    val knight = new Knight("Juan", 100, 10, 50, None, List(sword.get, wand.get))
    knight.doAction(new EquipWeapon("Equip weapon", List(sword.get)), knight)
    assertEquals(throwsWhenEquipping(knight, wand.get), true)
    assertEquals(knight.weapon, Some(sword.get))
    assertEquals(wand.get.owner, None)

  test("An allowed weapon does not throw an exception"):
    val knight = new Knight("Juan", 100, 10, 50, None, List(sword.get))
    assertEquals(throwsWhenEquipping(knight, sword.get), false)
    assertEquals(knight.weapon, Some(sword.get))