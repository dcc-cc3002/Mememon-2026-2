package cl.uchile.dcc
package model.units

import munit.FunSuite

class UnitTest extends FunSuite {
  test("Un unit empieza correctamente"){
    val enemy = new Enemy("Enemigo", 100, 15, 10, 5)
    
    assertEquals(enemy.healthPoints, 100)
    assertEquals(enemy.defensePoints, 10)
    assertEquals(enemy.weight, 5)
  }
  test("Un unit recibe daño mágico"){
    val unit = new Enemy("Enemigo", 100, 15, 10, 5)
    unit.receiveMagicDamage(30)
    assertEquals(unit.healthPoints, 70)
  }
  test("Un unit no puede tener vida negativa"){
    val unit = new Enemy("Enemigo", 20, 15, 10, 5)
    unit.receiveMagicDamage(100)
    assertEquals(unit.healthPoints, 0)
    assert(unit.isDefeated)
  }
  test("Un unit puede ser derrotado"){
    val unit = new Enemy("Enemigo", 10, 15, 10, 5)
    unit.receiveMagicDamage(20)
    assert(unit.isDefeated)
  }

  test("Un unit no puede recibir daño negativo"){
    val enemy = new Enemy("Enemigo", 100, 15, 10, 5)

    enemy.receiveMagicDamage(-20)
    assertEquals(enemy.healthPoints, 100)
  }
}