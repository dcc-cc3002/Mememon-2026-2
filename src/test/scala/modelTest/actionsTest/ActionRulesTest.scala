package cl.uchile.dcc
package modelTest.actionsTest

import model.actions.AbstractAction
import model.actions.actionTypes.*
import model.entities.Entity
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.{InvalidInput, WeaponUnequipped}
import model.items.weapons.weaponType.{Bow, Sword, Wand}

import munit.FunSuite

class ActionRulesTest extends FunSuite:
  var MyKnight: Knight = null
  var MyThief: Thief = null
  var MyArcher: Archer = null
  var MyWW: WhiteWizard = null
  var MyBW: BlackWizard = null
  var MyEnemy: Enemy = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyKnight = new Knight(100, 10, 10)
    MyThief = new Thief(100, 10, 10)
    MyArcher = new Archer(100, 10, 10)
    MyWW = new WhiteWizard(100, 10, 10, 100)
    MyBW = new BlackWizard(100, 10, 10, 100)
    MyEnemy = new Enemy(30, 200, 5, 10)
  }

  def AllSources: List[Entity] = List(MyKnight, MyThief, MyArcher, MyWW, MyBW, MyEnemy)

  test("A generic action cannot be executed by any source"){
    val MyAction: AbstractAction = new AbstractAction("Generic")
    assertEquals(MyAction.name, "Generic")
    for source <- AllSources do {
      intercept[InvalidInput] { source.doAction(MyAction, MyEnemy) }
    }
  }

  test("Actions keep their names"){
    assertEquals(new Attack().name, "Attack")
    assertEquals(new Move().name, "Move")
    assertEquals(new Heal().name, "Heal")
    assertEquals(new Purify().name, "Purify")
    assertEquals(new Thunder().name, "Thunder")
    assertEquals(new Meteorite().name, "Meteorite")
    assertEquals(new EquipWeapon().name, "EquipWeapon")
    assertEquals(new UnequipWeapon().name, "UnequipWeapon")
  }

  test("Every character can attack an enemy with its weapon"){
    val MyEquip = new EquipWeapon
    MyKnight.doAction(MyEquip, new Sword(25, 5, Some(MyKnight)))
    MyThief.doAction(MyEquip, new Sword(25, 5, Some(MyThief)))
    MyArcher.doAction(MyEquip, new Bow(25, 5, Some(MyArcher)))
    MyWW.doAction(MyEquip, new Wand(25, 5, Some(MyWW), 10))
    MyBW.doAction(MyEquip, new Wand(25, 5, Some(MyBW), 10))
    var ExpectedHP = 200
    for source <- List(MyKnight, MyThief, MyArcher, MyWW, MyBW) do {
      source.doAction(new Attack, MyEnemy)
      ExpectedHP -= 20
      assertEquals(MyEnemy.hp, ExpectedHP)
    }
  }

  test("Characters cannot attack without a weapon"){
    for source <- List(MyKnight, MyThief, MyArcher, MyWW, MyBW) do {
      intercept[WeaponUnequipped] { source.doAction(new Attack, MyEnemy) }
    }
    assertEquals(MyEnemy.hp, 200)
  }

  test("An enemy attack is reduced by defense and never heals"){
    MyEnemy.doAction(new Attack, MyKnight)
    assertEquals(MyKnight.hp, 80)
    val WeakEnemy = new Enemy(5, 100, 0, 10)
    WeakEnemy.doAction(new Attack, MyKnight)
    assertEquals(MyKnight.hp, 80)
    assertEquals(MyEnemy.attackPoints, 30)
    assertEquals(MyEnemy.damage, 30)
  }

  test("Damage never leaves negative HP"){
    val StrongEnemy = new Enemy(1000, 100, 0, 10)
    StrongEnemy.doAction(new Attack, MyKnight)
    assertEquals(MyKnight.hp, 0)
  }

  test("A character can unequip its own weapon"){
    MyKnight.doAction(new EquipWeapon, new Sword(25, 5,Some(MyKnight)))
    MyThief.doAction(new EquipWeapon, new Sword(25, 5, Some(MyThief)))
    MyArcher.doAction(new EquipWeapon, new Bow(25, 5, Some(MyArcher)))
    MyWW.doAction(new EquipWeapon, new Wand(25, 5, Some(MyWW), 10))
    MyBW.doAction(new EquipWeapon, new Wand(25, 5, Some(MyBW), 10))
    MyKnight.doAction(new UnequipWeapon, MyKnight)
    MyThief.doAction(new UnequipWeapon, MyThief)
    MyArcher.doAction(new UnequipWeapon, MyArcher)
    MyWW.doAction(new UnequipWeapon, MyWW)
    MyBW.doAction(new UnequipWeapon, MyBW)
    for character <- List(MyKnight, MyThief, MyArcher, MyWW, MyBW) do {
      assertEquals(character.weaponSlot, None)
    }
  }

  test("An enemy cannot use item actions"){
    intercept[InvalidInput] { MyEnemy.doAction(new EquipWeapon, new Sword(25, 5, Some(MyKnight))) }
    intercept[InvalidInput] { MyEnemy.doAction(new UnequipWeapon, MyEnemy) }
  }

  test("Unequipping something that is not a character fails"){
    intercept[InvalidInput] { MyKnight.doAction(new UnequipWeapon, MyEnemy) }
    intercept[InvalidInput] { MyKnight.doAction(new UnequipWeapon, new Sword(25, 5, Some(MyKnight))) }
  }
