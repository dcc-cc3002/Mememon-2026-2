package cl.uchile.dcc

import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

import munit.FunSuite

/** Behavioral checks for the mechanics corrected from the T1/T2 feedback. */
class RequiredMechanicsTest extends FunSuite:
  test("movement updates the unit's origin and destination panels"):
    val origin = new Panel(0, 0)
    val destination = new Panel(1, 0)
    origin.addAdjacent(destination)
    val knight = new Knight("knight", 100, 5, 10)
    origin.addUnit(knight)

    assert(knight.doAction(new MoveAction(), destination))
    assertEquals(knight.currentPanel, Some(destination))
    assert(!origin.units.contains(knight))
    assert(destination.units.contains(knight))

  test("using a health potion changes HP and removes it from inventory"):
    val knight = new Knight("knight", 100, 5, 10)
    knight.hp = 20
    val potion = new HealthPotion("health")
    knight.inventory = List(potion)

    assert(knight.doAction(new UsePotionAction(Some(potion)), knight))
    assertEquals(knight.hp, 40)
    assertEquals(knight.inventory, Nil)

  test("a white mage heals an ally and spends mana"):
    val mage = new WhiteMagician("white", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 5, 2, mage, 10))
    val ally = new Knight("ally", 100, 5, 10)
    ally.hp = 50

    assert(mage.doAction(new HealAction(), ally))
    assertEquals(ally.hp, 73)
    assertEquals(mage.mana, 35)

  test("a white mage purifies an enemy and spends mana"):
    val mage = new WhiteMagician("white", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new MagicStaff("staff", 5, 2, mage, 10))
    val enemy = new Enemy("enemy", 100, 5, 10, 10)

    assert(mage.doAction(new PurifyAction(), enemy))
    assertEquals(enemy.hp, 80)
    assertEquals(mage.mana, 25)

  test("a mage cannot cast the other school's spell"):
    val black = new BlackMagician("black", 100, 5, 10, 50)
    black.equippedWeapon = Some(new Wand("wand", 5, 2, black, 10))
    val enemy = new Enemy("enemy", 100, 5, 10, 10)

    intercept[IllegalArgumentException](black.doAction(new HealAction(), enemy))
    assertEquals(black.mana, 50)

  test("a mage needs a magical weapon to cast a spell"):
    val mage = new BlackMagician("black", 100, 5, 10, 50)
    val enemy = new Enemy("enemy", 100, 5, 10, 10)

    intercept[IllegalArgumentException](mage.doAction(new ThunderAction(), enemy))
    assertEquals(mage.mana, 50)

  test("equipping a weapon enforces class restrictions and supports unequipping"):
    val knight = new Knight("knight", 100, 5, 10)
    val bow = new Bow("bow", 10, 2, knight)
    val sword = new Sword("sword", 10, 2, knight)

    intercept[IllegalArgumentException](knight.doAction(new EquipAction(), bow))
    assert(knight.doAction(new EquipAction(), sword))
    assertEquals(knight.equippedWeapon, Some(sword))
    assert(knight.doAction(new EquipAction(), knight))
    assertEquals(knight.equippedWeapon, None)
    assertEquals(knight.weaponInventory, List(bow, sword))

  test("common strength potion increases defense by fifteen percent"):
    val knight = new Knight("knight", 100, 20, 10)
    val potion = new StrengthPotion("strength")
    knight.inventory = List(potion)

    assert(knight.doAction(new UsePotionAction(Some(potion)), knight))
    assertEquals(knight.defense, 23)

  test("mana potion restores thirty percent of a mage's maximum mana"):
    val mage = new WhiteMagician("white", 100, 5, 10, 100)
    mage.mana = 20
    val potion = new ManaPotion("mana")
    mage.inventory = List(potion)

    assert(mage.doAction(new UsePotionAction(Some(potion)), mage))
    assertEquals(mage.mana, 50)

  test("magic strength boosts only the next successful spell"):
    val mage = new BlackMagician("black", 100, 5, 10, 100)
    mage.equippedWeapon = Some(new Wand("wand", 5, 2, mage, 10))
    val potion = new MagicStrengthPotion("magic strength")
    mage.inventory = List(potion)
    val enemy = new Enemy("enemy", 100, 0, 10, 10)

    assert(mage.doAction(new UsePotionAction(Some(potion)), mage))
    assert(mage.doAction(new ThunderAction(), enemy))
    assertEquals(enemy.hp, 85)
    assertEquals(mage.magicDamageMultiplier, 1.0)
    val secondEnemy = new Enemy("second", 100, 0, 10, 10)
    assert(mage.doAction(new ThunderAction(), secondEnemy))
    assertEquals(secondEnemy.hp, 90)

  test("thunder spends mana and meteorite damages all units on its target panel"):
    val mage = new BlackMagician("black", 100, 5, 10, 100)
    mage.equippedWeapon = Some(new MagicStaff("staff", 5, 2, mage, 10))
    val panel = new Panel(0, 0)
    val first = new Enemy("first", 100, 0, 10, 10)
    val second = new Enemy("second", 100, 0, 10, 10)
    panel.addUnit(first)
    panel.addUnit(second)

    assert(mage.doAction(new MeteoriteAction(), panel))
    assertEquals(first.hp, 90)
    assertEquals(second.hp, 90)
    assertEquals(mage.mana, 50)

  test("magical potions do not affect common characters"):
    val knight = new Knight("knight", 100, 5, 10)
    val potion = new ManaPotion("mana")
    knight.inventory = List(potion)

    assert(!knight.doAction(new UsePotionAction(Some(potion)), knight))
    assertEquals(knight.inventory, List(potion))
