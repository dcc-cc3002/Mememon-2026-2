package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.weapons.Staff
import munit.FunSuite
import model.weapons.{Sword, Dagger, Bow, Wand}

class CharacterTypesTest extends FunSuite{
  test("El caballero puede equipar solo lo suyo"){
    val knight = new Knight("Caballero", 100, 10, 5)
    assert(knight.canEquip(new Sword("Espada", 20, 5)))
    assert(knight.canEquip(new Dagger("Daga", 15, 3)))
    assert(knight.canEquip(new Bow("Arco", 25, 6)))
    assert(!knight.canEquip(new Wand("Varita", 10, 4, 20)))
  }

  test("El arquero equipa solo lo suyo"){
    val archer = new Archer("Katniss", 100, 10, 5)
    assert(archer.canEquip(new Sword("Espada", 20, 5)))
    assert(archer.canEquip(new Bow("Arco", 25, 6)))
    assert(archer.canEquip(new Wand("Varita", 10, 4, 20)))
    assert(!archer.canEquip(new Staff("Bastón", 10, 5, 20)))
  }

  test ("El ladrón equipa lo suyo"){
    val thief = new Thief("Ladrón", 100, 10, 5)
    assert(thief.canEquip(new Sword("Espada", 20, 5)))
    assert(thief.canEquip(new Dagger("Daga", 15, 3)))
    assert(!thief.canEquip(new Bow("Arco", 25, 6)))
  }

  test("White mago equipa lo suyo"){
    val mage = new WhiteMagician("White", 100, 10, 5, 100)
    assert(mage.canEquip(new Bow("Arco", 25,6)))
    assert(mage.canEquip(new Wand("Varita", 10, 4, 20)))
    assert(mage.canEquip(new Staff("Bastón", 10, 5, 20)))
    assert(!mage.canEquip(new Sword("Espada", 20, 5)))
  }

  test("Black mago equipa lo suyo") {
    val mage = new BlackMagician("Black", 100, 10, 5, 100)
    assert(mage.canEquip(new Dagger("Daga", 15, 3)))
    assert(mage.canEquip(new Wand("Varita", 10, 4, 20)))
    assert(mage.canEquip(new Staff("Bastón", 10, 5, 20)))
    assert(!mage.canEquip(new Sword("Espada", 20, 5)))
  }
}
