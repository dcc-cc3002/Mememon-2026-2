package cl.uchile.dcc
package modelTest.itemsTest.weaponsTest

import model.actions.actionTypes.EquipWeapon
import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.Weapon
import model.items.weapons.weaponType.*

import munit.FunSuite

class WeaponEquipTest extends FunSuite:
  val equip = new EquipWeapon
  var myKnight: Knight = null
  var myThief: Thief = null
  var myArcher: Archer = null
  var myWW: WhiteWizard = null
  var myBW: BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit =
    myKnight = new Knight(100, 10, 10)
    myThief = new Thief(100, 10, 10)
    myArcher = new Archer(100, 10, 10)
    myWW = new WhiteWizard(100, 10, 10, 100)
    myBW = new BlackWizard(100, 10, 10, 100)

  def assertEquips(character: Character, weapon: Weapon): Unit =
    character.doAction(equip, weapon)
    assertEquals(character.weaponSlot, Some(weapon))
    assertEquals(weapon.owner, Some(character))

  def assertRejects(character: Character, weapon: Weapon): Unit =
    intercept[InvalidWeapon] { character.doAction(equip, weapon) }
    assertEquals(character.weaponSlot, None)

  test("A sword can be equipped by archers, knights, and thieves only"):
    assertEquips(myArcher, new Sword(20, 5, None))
    assertEquips(myKnight, new Sword(20, 5, None))
    assertEquips(myThief, new Sword(20, 5, None))
    assertRejects(myWW, new Sword(20, 5, None))
    assertRejects(myBW, new Sword(20, 5, None))

  test("A bow can be equipped by archers, knights, and white wizards only"):
    assertEquips(myArcher, new Bow(20, 5, None))
    assertEquips(myKnight, new Bow(20, 5, None))
    assertEquips(myWW, new Bow(20, 5, None))
    assertRejects(myThief, new Bow(20, 5, None))
    assertRejects(myBW, new Bow(20, 5, None))

  test("A dagger can be equipped by knights, thieves, and black wizards only"):
    assertEquips(myKnight, new Dagger(20, 5, None))
    assertEquips(myThief, new Dagger(20, 5, None))
    assertEquips(myBW, new Dagger(20, 5, None))
    assertRejects(myArcher, new Dagger(20, 5, None))
    assertRejects(myWW, new Dagger(20, 5, None))

  test("A staff can be equipped by wizards only"):
    assertEquips(myWW, new Staff(20, 5, None, 30))
    assertEquips(myBW, new Staff(20, 5, None, 30))
    assertRejects(myArcher, new Staff(20, 5, None, 30))
    assertRejects(myKnight, new Staff(20, 5, None, 30))
    assertRejects(myThief, new Staff(20, 5, None, 30))

  test("A wand can be equipped by archers and wizards only"):
    assertEquips(myArcher, new Wand(20, 5, None, 30))
    assertEquips(myWW, new Wand(20, 5, None, 30))
    assertEquips(myBW, new Wand(20, 5, None, 30))
    assertRejects(myKnight, new Wand(20, 5, None, 30))
    assertRejects(myThief, new Wand(20, 5, None, 30))

  test("Weapons keep their names, attack points, and weights"):
    val staff = new Staff(20, 6, None, 30)
    assertEquals(staff.name, "Staff")
    assertEquals(staff.damage, 20)
    assertEquals(staff.weight, 6)
    assertEquals(staff.magicDamage, 30)
