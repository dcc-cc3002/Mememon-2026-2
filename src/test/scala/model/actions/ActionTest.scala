package cl.uchile.dcc
package model.actions

import munit.FunSuite

class ActionTest extends FunSuite {
  test("Attack permite atacar a un objetivo") {
    val knight = new Knight("Knight", 100, 10, 5)
    val enemy = new Enemy("Goblin", 100, 0, 10, 5)

    knight.equipWeapon(new Sword())
    knight.executeAction("attack", enemy)

    assert(enemy.healthPoints < 100)
  }

  test("Attack falla cuando el personaje no tiene arma") {
    val knight = new Knight("Knight", 100, 10, 5)
    val enemy = new Enemy("Goblin", 100, 0, 10, 5)

    intercept[IllegalStateException] {
      knight.executeAction("attack", enemy)
    }
  }

  test("ConsumePotion consume una poción del inventario") {
    val knight = new Knight("Knight", 100, 10, 5)
    val potion = new HealingPotion()

    knight.addToInventory(potion)
    knight.receiveAttack(50)
    knight.executeAction("consume-potion", potion)

    assert(knight.healthPoints > 50)
  }

  test("EquipWeapon permite equipar un arma compatible") {
    val knight = new Knight("Knight", 100, 10, 5)
    val sword = new Sword()

    knight.addToInventory(sword)
    knight.executeAction("equip-weapon", sword)

    assertEquals(knight.equippedWeapon, Some(sword))
  }
}