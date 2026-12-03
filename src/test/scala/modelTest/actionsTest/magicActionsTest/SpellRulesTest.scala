package cl.uchile.dcc
package modelTest.actionsTest.magicActionsTest

import model.actions.actionTypes.*
import model.entities.characters.characterTypes.{BlackWizard, Knight, WhiteWizard}
import model.entities.enemy.Enemy
import model.exceptions.{InvalidSpell, InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}
import model.items.potions.potionTypes.MagicStrength
import model.items.weapons.weaponType.{Bow, Dagger, Staff, Wand}

import munit.FunSuite

class SpellRulesTest extends FunSuite:
  var MyKnight: Knight = null
  var MyWW: WhiteWizard = null
  var MyBW: BlackWizard = null
  var MyEnemy: Enemy = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyKnight = new Knight(100, 0, 10)
    MyWW = new WhiteWizard(100, 0, 10, 100)
    MyBW = new BlackWizard(100, 0, 10, 100)
    MyEnemy = new Enemy(50, 200, 5, 10)
  }

  test("Thunder deals the magic damage of the weapon and costs 20 mana"){
    MyBW.doAction(new EquipWeapon, new Wand(10, 5, Some(MyBW), 30))
    MyBW.doAction(new Thunder, MyEnemy)
    assertEquals(MyEnemy.HP, 170)
    assertEquals(MyBW.Mana, 80)
  }

  test("An empowered Thunder deals 50% more damage only once"){
    MyBW.doAction(new EquipWeapon, new Staff(10, 5, Some(MyBW), 30))
    MyBW.doAction(new ConsumePotion, new MagicStrength)
    assert(MyBW.EmpoweredSpell)
    MyBW.doAction(new Thunder, MyEnemy)
    assertEquals(MyEnemy.HP, 155)
    assert(!MyBW.EmpoweredSpell)
    MyBW.doAction(new Thunder, MyEnemy)
    assertEquals(MyEnemy.HP, 125)
  }

  test("Thunder fails without mana, without a magic weapon or without a weapon"){
    intercept[WeaponUnequipped] { MyBW.doAction(new Thunder, MyEnemy) }
    MyBW.doAction(new EquipWeapon, new Dagger(10, 5, Some(MyBW)))
    intercept[InvalidWeaponToSpell] { MyBW.doAction(new Thunder, MyEnemy) }
    val TiredBW = new BlackWizard(100, 0, 10, 10)
    TiredBW.doAction(new EquipWeapon, new Wand(10, 5, Some(TiredBW), 30))
    intercept[NotEnoughMana] { TiredBW.doAction(new Thunder, MyEnemy) }
    assertEquals(MyEnemy.HP, 200)
  }

  test("Heal restores HP to a character and costs 15 mana"){
    MyEnemy.doAction(new Attack, MyKnight)
    assertEquals(MyKnight.HP, 50)
    MyWW.doAction(new EquipWeapon, new Staff(10, 5, Some(MyWW), 20))
    MyWW.doAction(new Heal, MyKnight)
    assertEquals(MyKnight.HP, 75)
    assertEquals(MyWW.Mana, 85)
  }

  test("An empowered Heal restores 50% more and never exceeds the maximum HP"){
    MyEnemy.doAction(new Attack, MyKnight)
    MyWW.doAction(new EquipWeapon, new Wand(10, 5, Some(MyWW), 20))
    MyWW.doAction(new ConsumePotion, new MagicStrength)
    MyWW.doAction(new Heal, MyKnight)
    assertEquals(MyKnight.HP, 87)
    assert(!MyWW.EmpoweredSpell)
    MyWW.doAction(new Heal, MyKnight)
    assertEquals(MyKnight.HP, 100)
  }

  test("Heal fails without mana, without a magic weapon or without a weapon"){
    intercept[WeaponUnequipped] { MyWW.doAction(new Heal, MyKnight) }
    MyWW.doAction(new EquipWeapon, new Bow(10, 5, Some(MyWW)))
    intercept[InvalidWeaponToSpell] { MyWW.doAction(new Heal, MyKnight) }
    val TiredWW = new WhiteWizard(100, 0, 10, 10)
    TiredWW.doAction(new EquipWeapon, new Staff(10, 5, Some(TiredWW), 20))
    intercept[NotEnoughMana] { TiredWW.doAction(new Heal, MyKnight) }
  }

  test("Purify damages an enemy based on its HP and costs 25 mana"){
    MyWW.doAction(new EquipWeapon, new Staff(10, 5, Some(MyWW), 20))
    MyWW.doAction(new Purify, MyEnemy)
    assertEquals(MyEnemy.HP, 160)
    assertEquals(MyWW.Mana, 75)
  }

  test("An empowered Purify deals 50% more damage"){
    MyWW.doAction(new EquipWeapon, new Staff(10, 5, Some(MyWW), 20))
    MyWW.doAction(new ConsumePotion, new MagicStrength)
    MyWW.doAction(new Purify, MyEnemy)
    assertEquals(MyEnemy.HP, 140)
    assert(!MyWW.EmpoweredSpell)
  }

  test("Purify fails without mana, without a magic weapon or without a weapon"){
    intercept[WeaponUnequipped] { MyWW.doAction(new Purify, MyEnemy) }
    MyWW.doAction(new EquipWeapon, new Bow(10, 5, Some(MyWW)))
    intercept[InvalidWeaponToSpell] { MyWW.doAction(new Purify, MyEnemy) }
    val TiredWW = new WhiteWizard(100, 0, 10, 20)
    TiredWW.doAction(new EquipWeapon, new Staff(10, 5, Some(TiredWW), 20))
    intercept[NotEnoughMana] { TiredWW.doAction(new Purify, MyEnemy) }
    assertEquals(MyEnemy.HP, 200)
  }

  test("Spells only work on valid targets"){
    MyWW.doAction(new EquipWeapon, new Staff(10, 5, Some(MyWW), 20))
    MyBW.doAction(new EquipWeapon, new Staff(10, 5, Some(MyBW), 20))
    intercept[InvalidSpell] { MyWW.doAction(new Heal, MyEnemy) }
    intercept[InvalidSpell] { MyWW.doAction(new Purify, MyKnight) }
    intercept[InvalidSpell] { MyBW.doAction(new Meteorite, MyEnemy) }
    intercept[InvalidSpell] { MyBW.doAction(new Meteorite, MyKnight) }
  }
