package cl.uchile.dcc
package modelTest.actionsTest.magicActionsTest

import model.actions.actionTypes.*
import model.entities.characters.characterTypes.{BlackWizard, Knight, WhiteWizard}
import model.entities.enemy.Enemy
import model.exceptions.{InvalidSpell, InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}
import model.items.potions.potionTypes.MagicStrength
import model.items.weapons.weaponType.{Bow, Dagger, Staff, Wand}
import model.map.Panel

import munit.FunSuite

class SpellRulesTest extends FunSuite:
  var myKnight: Knight = null
  var myWW: WhiteWizard = null
  var myBW: BlackWizard = null
  var myEnemy: Enemy = null

  override def beforeEach(context: BeforeEach): Unit =
    myKnight = new Knight(100, 0, 10)
    myWW = new WhiteWizard(100, 0, 10, 100)
    myBW = new BlackWizard(100, 0, 10, 100)
    myEnemy = new Enemy(50, 200, 5, 10)

  test("Thunder deals the magic damage of the weapon and costs 20 mana"):
    myBW.doAction(new EquipWeapon, new Wand(10, 5, Some(myBW), 30))
    myBW.doAction(new Thunder, myEnemy)
    assertEquals(myEnemy.hp, 170)
    assertEquals(myBW.mana, 80)

  test("An empowered Thunder deals 50% more damage only once"):
    myBW.doAction(new EquipWeapon, new Staff(10, 5, Some(myBW), 30))
    myBW.doAction(new ConsumePotion, new MagicStrength)
    assert(myBW.empoweredSpell)
    myBW.doAction(new Thunder, myEnemy)
    assertEquals(myEnemy.hp, 155)
    assert(!myBW.empoweredSpell)
    myBW.doAction(new Thunder, myEnemy)
    assertEquals(myEnemy.hp, 125)

  test("Thunder fails without mana, without a magic weapon, or without a weapon"):
    intercept[WeaponUnequipped] { myBW.doAction(new Thunder, myEnemy) }
    myBW.doAction(new EquipWeapon, new Dagger(10, 5, Some(myBW)))
    intercept[InvalidWeaponToSpell] { myBW.doAction(new Thunder, myEnemy) }
    val tiredBW = new BlackWizard(100, 0, 10, 10)
    tiredBW.doAction(new EquipWeapon, new Wand(10, 5, Some(tiredBW), 30))
    intercept[NotEnoughMana] { tiredBW.doAction(new Thunder, myEnemy) }
    assertEquals(myEnemy.hp, 200)

  test("Meteorite damages all living units on a panel and respects MagicStrength empowerment"):
    val panel = new Panel(1, 1)
    panel.addEntity(myEnemy)
    panel.addEntity(myKnight)
    myBW.doAction(new EquipWeapon, new Staff(10, 5, Some(myBW), 20))
    myBW.doAction(new ConsumePotion, new MagicStrength)
    myBW.doAction(new Meteorite, panel)
    assertEquals(myEnemy.hp, 170)
    assertEquals(myKnight.hp, 70)
    assertEquals(myBW.mana, 50)
    assert(!myBW.empoweredSpell)

  test("Heal restores HP to a character and costs 15 mana"):
    myEnemy.doAction(new Attack, myKnight)
    assertEquals(myKnight.hp, 50)
    myWW.doAction(new EquipWeapon, new Staff(10, 5, Some(myWW), 20))
    myWW.doAction(new Heal, myKnight)
    assertEquals(myKnight.hp, 75)
    assertEquals(myWW.mana, 85)

  test("An empowered Heal restores 50% more and never exceeds the maximum HP"):
    myEnemy.doAction(new Attack, myKnight)
    myWW.doAction(new EquipWeapon, new Wand(10, 5, Some(myWW), 20))
    myWW.doAction(new ConsumePotion, new MagicStrength)
    myWW.doAction(new Heal, myKnight)
    assertEquals(myKnight.hp, 87)
    assert(!myWW.empoweredSpell)
    myWW.doAction(new Heal, myKnight)
    assertEquals(myKnight.hp, 100)

  test("Heal fails without mana, without a magic weapon, or without a weapon"):
    intercept[WeaponUnequipped] { myWW.doAction(new Heal, myKnight) }
    myWW.doAction(new EquipWeapon, new Bow(10, 5, Some(myWW)))
    intercept[InvalidWeaponToSpell] { myWW.doAction(new Heal, myKnight) }
    val tiredWW = new WhiteWizard(100, 0, 10, 10)
    tiredWW.doAction(new EquipWeapon, new Staff(10, 5, Some(tiredWW), 20))
    intercept[NotEnoughMana] { tiredWW.doAction(new Heal, myKnight) }

  test("Purify damages an enemy based on its HP and costs 25 mana"):
    myWW.doAction(new EquipWeapon, new Staff(10, 5, Some(myWW), 20))
    myWW.doAction(new Purify, myEnemy)
    assertEquals(myEnemy.hp, 160)
    assertEquals(myWW.mana, 75)

  test("An empowered Purify deals 50% more damage"):
    myWW.doAction(new EquipWeapon, new Staff(10, 5, Some(myWW), 20))
    myWW.doAction(new ConsumePotion, new MagicStrength)
    myWW.doAction(new Purify, myEnemy)
    assertEquals(myEnemy.hp, 140)
    assert(!myWW.empoweredSpell)

  test("Purify fails without mana, without a magic weapon, or without a weapon"):
    intercept[WeaponUnequipped] { myWW.doAction(new Purify, myEnemy) }
    myWW.doAction(new EquipWeapon, new Bow(10, 5, Some(myWW)))
    intercept[InvalidWeaponToSpell] { myWW.doAction(new Purify, myEnemy) }
    val tiredWW = new WhiteWizard(100, 0, 10, 20)
    tiredWW.doAction(new EquipWeapon, new Staff(10, 5, Some(tiredWW), 20))
    intercept[NotEnoughMana] { tiredWW.doAction(new Purify, myEnemy) }
    assertEquals(myEnemy.hp, 200)

  test("Spells only work on valid targets"):
    myWW.doAction(new EquipWeapon, new Staff(10, 5, Some(myWW), 20))
    myBW.doAction(new EquipWeapon, new Staff(10, 5, Some(myBW), 20))
    intercept[InvalidSpell] { myWW.doAction(new Heal, myEnemy) }
    intercept[InvalidSpell] { myWW.doAction(new Purify, myKnight) }
    intercept[InvalidSpell] { myBW.doAction(new Meteorite, myEnemy) }
    intercept[InvalidSpell] { myBW.doAction(new Meteorite, myKnight) }
