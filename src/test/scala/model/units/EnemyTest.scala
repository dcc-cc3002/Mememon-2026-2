package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.weapons.Sword
import munit.FunSuite

class EnemyTest extends FunSuite {
  test("El enemigo tiene puntos de ataque"){
    val enemy = new Enemy("JAKast", 100, 2, 10, 5)
    assertEquals(enemy.attackPoints, 20)
  }
  test("Enemigo ataca"){
    val enemy = new Enemy("Enemigo", 100, 20, 10, 5)
    val knight = new Knight("Caballero", 100, 5, 5)
    enemy.executeAction("attack", knight)
    assertEquals(knight.healthPoints, 85)
  }
  test("El enemigo no puede equipar armas"){
    val enemy = new Enemy("Enemigo", 100, 20, 10, 5)
    val sword = new Sword("Espada", 30, 5)
    intercept[IllegalArgumentException]{
      enemy.equipWeapon(sword)
    }
  }

  test("El enemigo puede recibir una purificación"){
    val enemy = new Enemy("Enemigo", 100, 20, 10, 5)

    enemy.receivePurification(30)
    assertEquals(enemy.healthPoints, 70)
  }
}