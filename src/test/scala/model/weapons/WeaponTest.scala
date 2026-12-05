package cl.uchile.dcc
package model.weapons

import munit.FunSuite

class WeaponTest extends FunSuite {
  test("La espada tiene los atributos correctos"){
    val sword = new Sword
    assertEquals(sword.weaponType, "sword")
    assert(sword.attackPoints > 0)
    assert(sword.weight > 0)
  }
  test ("La daga con sus atributos"){
    val dagger = new Dagger()
    assertEquals(dagger.weaponType, "dagger")
    assert(dagger.attackPoints > 0)
  }
  
  test("Arco y sus atributos"){
    val bow = new Bow()
    assertEquals(bow.weaponType, "bow")
    assert(bow.attackPoints > 0)
  }
  test("Varita y su ataque mágico"){
    val wand = new Wand()
    assertEquals(wand.weaponType, "wand")
    assert(wand.magicAttackPoints > 0)
  }
  test("Bastón y su ataque mágico"){
    val staff = new Staff()
    assertEquals(staff.weaponType, "staff")
    assert(staff.magicAttackPoints > 0)
  }
}