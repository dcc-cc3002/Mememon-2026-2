package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.weapons.Staff
import munit.FunSuite

class CharacterTypesTest extends FunSuite{
  test("El caballero puede equipar lo suyo"){
    val knight = new Knight("Caballero", 100, 10, 5)
    assert(knight.canEquip(new Sword()))
    assert(knight.canEquip(new Dagger()))
    assert(knight.canEquip(new Bow()))
    assert(!knight.canEquip(new Wand()))
  }

  test("El arquero equipa solo lo suyo"){
    val archer = new Archer("Katniss", 100, 10, 5)
    assert(archer.canEquip(new Sword()))
    assert(archer.canEquip(new Bow()))
    assert(archer.canEquip(new Wand()))
    assert(!archer.canEquip(new Staff()))
  }

  test ("El ladrón equipa lo suyo"){
    val thief = new Thief("Ladrón", 100, 10, 5)
    assert(thief.canEquip(new Sworf()))
    assert(thief.canEquip(new Dagger()))
    assert(!thief.canEquip(new Bow()))
  }

  test("White mago equipa lo suyo"){
    val mage = new WhiteMagician("White", 100, 10, 5, 100)
    assert(mage.canEquip(new Bow()))
    assert(mage.canEquip(new Wand()))
    assert(mage.canEquip(new Staff()))
    assert(!mage.canEquip(new Sword()))
  }

  test("Black mago equipa lo suyo"){
    val mage = new BlackMagician("Black", 100, 10, 5, 100)
    assert(mage.canEquip(new Dagger()))
    assert(mage.canEquip(new Wand()))
    assert(mage.canEquip(new Staff()))
    assert(!mage.canEquip(new Sword()))
}
