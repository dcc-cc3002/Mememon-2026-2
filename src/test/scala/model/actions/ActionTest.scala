package cl.uchile.dcc
package model.actions

import munit.FunSuite
import model.units.{Enemy, Knight}
import model.weapons.Sword
import model.potions.HealingPotion
import model.{Panel, Source}

class ActionTest extends FunSuite {
  test("Attack permite que un personaje ataque") {
    val knight = new Knight("Caballero", 100, 10, 5)
    val enemy = new Enemy("Enemigo", 100, 0, 10, 5)
    val sword = new Sword("Espadín", 30, 5)

    knight.addToInventory(sword)
    knight.equipWeapon(sword)
    knight.executeAction("attack", enemy)

    assertEquals(enemy.healthPoints, 80)
  }

  test("Attack falla cuando el personaje no tiene arma") {
    val knight = new Knight("Caballero", 100, 10, 5)
    val enemy = new Enemy("Enemigo", 100, 0, 10, 5)

    intercept[IllegalArgumentException] {
      knight.executeAction("attack", enemy)
    }
  }

  test("ConsumePotion consume una poción del inventario") {
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new HealingPotion("Curación")

    knight.addToInventory(potion)
    knight.receiveMagicDamage(50)
    knight.executeAction("consumePotion", potion)

    assertEquals(knight.healthPoints, 70)
    assert(!knight.getInventory.contains(potion))
  }

  test("EquipWeapon equipa un arma compatible") {
    val knight = new Knight("Caballero", 100, 10, 5)
    val sword = new Sword("Espadín", 30, 5)

    knight.addToInventory(sword)
    knight.executeAction("equipWeapon", sword)

    assertEquals(knight.equippedWeapon, Some(sword))
  }
  
  test("Move mueve un unit para el lado"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val panel = new Panel()
    
    panel.addUnit(knight, 0, 0)
    val move = new Move(0, 1)
    move.doAction(knight, panel)
    
    assertEquals(panel.positionOf(knight), Some((0, 1)))
  }
}