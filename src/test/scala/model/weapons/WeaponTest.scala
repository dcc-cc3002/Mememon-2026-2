package cl.uchile.dcc
package model.weapons

import munit.FunSuite

class WeaponTest extends FunSuite {
  test("La espada tiene los atributos correctos"){
    val sword = new Sword("Espada", 30, 5)
    assertEquals(sword.weaponType, "sword")
    assertEquals(sword.attackPoints, 30)
    assertEquals(sword.weight, 5)
  }
  test ("La daga con sus atributos"){
    val dagger = new Dagger("Daga", 20, 3)
    assertEquals(dagger.weaponType, "dagger")
    assertEquals(dagger.attackPoints, 20)
  }
  
  test("Arco y sus atributos"){
    val bow = new Bow("Arco", 25, 6)
    assertEquals(bow.weaponType, "bow")
    assertEquals(bow.attackPoints, 25)
  }
  test("Varita y su ataque mágico"){
    val wand = new Wand("Varita", 10, 4, 30)
    assertEquals(wand.weaponType, "wand")
    assertEquals(wand.attackPoints, 10)
    assertEquals(wand.magicAttackPoints, 30)
  }
  test("Bastón y su ataque mágico"){
    val staff = new Staff("Staff", 15, 5, 40)
    assertEquals(staff.weaponType, "staff")
    assertEquals(staff.attackPoints, 15)
    assertEquals(staff.magicAttackPoints, 40)
  }
}