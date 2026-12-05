package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.potions.HealingPotion
import munit.FunSuite

class CharacterTest extends FunSuite {
  test("El personaje empieza sin armas"){
    val character = new Knight("Caballero", 100, 25, 15)

    assertEquals(character.equippedWeapon, None)
  }
  test ("El personaje puede recibir objetos en su inventario"){
    val character = new Knight("Caballero", 100, 10, 5)
    val potion = new HealingPotion()
    character.addToInventory(potion)
    assert(character.inventory.contains(potion))
  }
  test("El personaje puede equipar un arma compatible"){
    val character = new Knight("Caballero", 100, 10, 5)
    val sword = new Sword()
    character.equippedWeapon(sword)
    assertEquals(character.equippedWeapon, Some(sword))
  }
  test("El personaje no puede equipar un arma que no sea compatible"){
    val character = new Thief("Ladrón", 100, 10, 5)
    val bow = new Bow()
    intercept[IllegalArgumentException]{
      character.equippedWeapon(bow)
    }
  }
  test("El personaje puede recuperar vida"){
    val character = new Knight("Caballero", 100, 10, 5)
    character.receiveAttack(40)
    character.heal(20)
    assertEquals(character.healthPoints, 80)
  }
  
}