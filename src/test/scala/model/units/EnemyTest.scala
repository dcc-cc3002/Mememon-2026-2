package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.weapons.Sword
import munit.FunSuite

class EnemyTest extends FunSuite {
  test("El enemigo tiene puntos de ataque"){
    val enemy = new Enemy("JAKast", 100, 10, 20, 5)
    assertEquals(enemy.attackPoints, 20)
  }
  test("Enemigo ataca"){
    val enemy = new Enemy("Enemigo", 100, 10, 20,5)
    val target = new Knight("Caballero", 100, 5, 5)
    enemy.executeAction("attack", target)
    assertEquals(target.healthPoints, 85)
  }
  test("El enemigo no puede equipar armas"){
    val enemy = new Enemy("Enemigo", 100, 10, 20, 5)
    val sword = new Sword()
    intercept[UnsupportedOperationException]{
      enemy.equipWeapon(sword)
    }
  }
}