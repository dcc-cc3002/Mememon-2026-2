package cl.uchile.dcc
package modelTest.itemsTest.weaponsTest

import model.actions.actionTypes.EquipWeapon
import model.entities.characters.DefaultCharacter
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.Weapon
import model.items.weapons.weaponType.*

import munit.FunSuite

class WeaponEquipTest extends FunSuite:
  val MyEquip: EquipWeapon = new EquipWeapon
  var MyKnight: Knight = null
  var MyThief: Thief = null
  var MyArcher: Archer = null
  var MyWW: WhiteWizard = null
  var MyBW: BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyKnight = new Knight(100, 10, 10)
    MyThief = new Thief(100, 10, 10)
    MyArcher = new Archer(100, 10, 10)
    MyWW = new WhiteWizard(100, 10, 10, 100)
    MyBW = new BlackWizard(100, 10, 10, 100)
  }

  def AssertEquips(character: DefaultCharacter, weapon: Weapon): Unit = {
    character.doAction(MyEquip, weapon)
    assertEquals(character.WeaponSlot, Some(weapon))
  }

  def AssertRejects(character: DefaultCharacter, weapon: Weapon): Unit = {
    intercept[InvalidWeapon] { character.doAction(MyEquip, weapon) }
    assertEquals(character.WeaponSlot, None)
  }

  test("A sword can be equipped by archers, knights and thieves only"){
    AssertEquips(MyArcher, new Sword(20, 5, Some(MyArcher)))
    AssertEquips(MyKnight, new Sword(20, 5, Some(MyKnight)))
    AssertEquips(MyThief, new Sword(20, 5, Some(MyThief)))
    AssertRejects(MyWW, new Sword(20, 5, Some(MyWW)))
    AssertRejects(MyBW, new Sword(20, 5, Some(MyBW)))
  }

  test("A bow can be equipped by archers, knights and white wizards only"){
    AssertEquips(MyArcher, new Bow(20, 5, Some(MyArcher)))
    AssertEquips(MyKnight, new Bow(20, 5, Some(MyKnight)))
    AssertEquips(MyWW, new Bow(20, 5, Some(MyWW)))
    AssertRejects(MyThief, new Bow(20, 5, Some(MyThief)))
    AssertRejects(MyBW, new Bow(20, 5, Some(MyBW)))
  }

  test("A dagger can be equipped by knights, thieves and black wizards only"){
    AssertEquips(MyKnight, new Dagger(20, 5, Some(MyKnight)))
    AssertEquips(MyThief, new Dagger(20, 5, Some(MyThief)))
    AssertEquips(MyBW, new Dagger(20, 5, Some(MyBW)))
    AssertRejects(MyArcher, new Dagger(20, 5, Some(MyArcher)))
    AssertRejects(MyWW, new Dagger(20, 5, Some(MyWW)))
  }

  test("A staff can be equipped by wizards only"){
    AssertEquips(MyWW, new Staff(20, 5, Some(MyWW), 30))
    AssertEquips(MyBW, new Staff(20, 5, Some(MyBW), 30))
    AssertRejects(MyArcher, new Staff(20, 5, Some(MyArcher), 30))
    AssertRejects(MyKnight, new Staff(20, 5, Some(MyKnight), 30))
    AssertRejects(MyThief, new Staff(20, 5, Some(MyThief), 30))
  }

  test("A wand can be equipped by archers and wizards only"){
    AssertEquips(MyArcher, new Wand(20, 5, Some(MyArcher), 30))
    AssertEquips(MyWW, new Wand(20, 5, Some(MyWW), 30))
    AssertEquips(MyBW, new Wand(20, 5, Some(MyBW), 30))
    AssertRejects(MyKnight, new Wand(20, 5, Some(MyKnight), 30))
    AssertRejects(MyThief, new Wand(20, 5, Some(MyThief), 30))
  }

  test("Weapons keep their names and attack points"){
    val MyStaff = new Staff(20, 5, Some(MyWW), 30)
    assertEquals(MyStaff.Name, "Staff")
    assertEquals(MyStaff.Damage, 20)
    assertEquals(MyStaff.MagicDamage, 30)
    assertEquals(new Sword(20, 5, Some(MyKnight)).Name, "Sword")
    assertEquals(new Dagger(20, 5, Some(MyKnight)).Name, "Dagger")
  }
