package cl.uchile.dcc
package model.units

import munit.FunSuite

class UnitTest extends FunSuite {
  test("Un unit empieza con puntos de vida"){
    val enemy = new Enemy("Enemigo", 100, 15, 10, 5)
    
    assertEquals(enemy.healthPoints, 100)
    assertEquals(enemy.defensePoints, 10)
    assertEquals(enemy.weight, 5)
  }
  test("Un unit recibe daño"){
    val unit = new Enemy("Enemigo", 100, 15, 10, 5)
    unit.receiveAttack(30)
    assertEquals(unit.healthPoints, 80)
  }
  test("Un unit no puede tener vida negativa"){
    val unit = new Enemy("Enemigo", 20, 0, 30, 5)
    unit.receiveAttack(100)
    assertEquals(unit.healthPoints, 0)
    assert(unit.isDefeated)
  }
  test("Un unit puede estar derrotadx"){
    val unit = new Enemy("Enemigo", 10, 0, 20, 5)
    unit.receiveAttack(20)
    assert(unit.isDefeated)
  }
}