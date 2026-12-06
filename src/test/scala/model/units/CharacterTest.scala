package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.potions.HealingPotion
import munit.FunSuite
import model.weapons.{Sword, Bow, Dagger}

class CharacterTest extends FunSuite {
  test("El personaje empieza sin armas"){
    val character = new Knight("Caballero", 100, 25, 15)

    assertEquals(character.equippedWeapon, None)
  }
  
  test ("El personaje puede recibir objetos en su inventario"){
    val character = new Knight("Caballero", 100, 10, 5)
    val potion = new HealingPotion("Curación")
    
    character.addToInventory(potion)
    assert(character.getInventory.contains(potion))
  }
  
  test("El personaje equipa un arma compatible"){
    val character = new Knight("Caballero", 100, 10, 5)
    val sword = new Sword("Espadín", 30, 5)
    
    character.addToInventory(sword)
    character.equipWeapon(sword)
    
    assertEquals(character.equippedWeapon, Some(sword))
  }
  test("El personaje no puede equipar un arma que no sea compatible"){
    val character = new Thief("Ladrón", 100, 10, 5)
    val bow = new Bow("Arco", 20, 5)
    
    character.addToInventory(bow)
    
    intercept[IllegalArgumentException]{
      character.equipWeapon(bow)
    }
  }
  test("El personaje puede recuperar vida"){
    val character = new Knight("Caballero", 100, 10, 5)
    
    character.receiveMagicDamage(40)
    character.heal(20)
    assertEquals(character.healthPoints, 80)
  }
  
  test("El personaje no puede tener más que un máximo de vida"){
    val character = new Knight("Caballero", 100, 10, 5)
    
    character.receiveMagicDamage(10)
    character.heal(50)
    
    assertEquals(character.healthPoints, 100)
  }
  
  test("Equipar una nueva arma reemplaza a la anterior") {
    val character = new Knight("Caballero", 100, 10, 5)
    val sword = new Sword("Espadín", 30, 5)
    val dagger = new Dagger("Daga", 20, 3)

    character.addToInventory(sword)
    character.addToInventory(dagger)

    character.equipWeapon(sword)
    character.equipWeapon(dagger)

    assertEquals(character.equippedWeapon, Some(dagger))
    assertEquals(sword.owner, None)
    assertEquals(dagger.owner, Some(character))
  }
}