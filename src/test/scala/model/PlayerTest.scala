package cl.uchile.dcc
package model

import model.units.{Knight, Enemy}
import munit.FunSuite

class PlayerTest extends FunSuite {
  test("El jugador empieza con units con vida") {
    val knight = new Knight("Caballero", 100, 10, 5)
    val player = new Player(List(knight))

    assert(!player.isDefeated)
    assertEquals(player.aliveUnits.size, 1)
  }
  
  test("El jugador es derrotado cuando todos los units son derrotados"){
    val knight = new Knight("Caballero", 100, 10, 5)
    knight.receiveMagicDamage(100)
    val player = new Player(List(knight))
    
    assert(player.isDefeated)
    assertEquals(player.aliveUnits.size, 0)
  }
  
  test("El jugador puede tener muchos units"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val enemy = new Enemy("Enemigo", 100, 10, 5, 5)
    val player = new Player(List(knight, enemy))
    
    assertEquals(player.aliveUnits.size, 2)
  }
  
}