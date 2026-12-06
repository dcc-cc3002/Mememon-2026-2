package cl.uchile.dcc
package model.spells

import munit.FunSuite
import model.units.{BlackMagician, Enemy, WhiteMagician, Knight}
import model.weapons.Wand
import model.Panel

class SpellTest extends munit.FunSuite {
  test("Trueno consume maná y causa daño"){
    val wand = new Wand("Varita", 100, 5, 30)
    val enemy = new Enemy("Enemigo", 100, 10, 10, 5)
    val magician = new BlackMagician("Black", 100, 10, 5, 100)
    
    magician.addToInventory(wand)
    magician.equipWeapon(wand)
    
    val spell = new Thunder

    spell.castOnUnit(magician, enemy)

    assertEquals(magician.manaPoints, 80)
    assertEquals(enemy.healthPoints, 70)
  }

  test("Meteor afecta a los units del panel objetivo") {
    val magician = new BlackMagician("Black", 100, 10, 5, 100)
    val enemy = new Enemy("Enemigo", 100, 10, 10, 5)
    val panel = new Panel()
    val wand = new Wand("Varita", 10, 5, 30)

    magician.addToInventory(wand)
    magician.equipWeapon(wand)
    panel.addUnit(enemy, 0, 0)

    val spell = new Meteor
    spell.castOnPanel(magician, panel)

    assertEquals(enemy.healthPoints, 70)
    assertEquals(magician.manaPoints, 50)
  }

  test("HealingSpell recupera vida") {
    val magician = new WhiteMagician("White", 100, 10, 5, 100)
    val target = new Knight("Caballero", 100, 10, 5)
    val wand = new Wand("Varita", 10, 5 ,40)

    magician.addToInventory(wand)
    magician.equipWeapon(wand)
    target.receiveMagicDamage(50)

    val spell = new HealingSpell
    
    spell.castOnUnit(magician, target)

    assertEquals(target.healthPoints, 80)
    assertEquals(magician.manaPoints, 85)
  }

  test("Purification le genera daño a un enemigo") {
    val magician = new WhiteMagician("White", 100, 10, 5, 100)
    val enemy = new Enemy("Enemigo", 100, 10, 10, 5)
    val wand = new Wand("Wand",10, 5, 40)

    magician.addToInventory(wand)
    magician.equipWeapon(wand)

    val spell = new Purification
    spell.castOnUnit(magician, enemy)

    assertEquals(enemy.healthPoints, 65)
    assertEquals(magician.manaPoints, 75)
  }
  
  test("Spell no se puede usar sin maná"){
    val magician = new BlackMagician("Black", 100, 10, 5, 10)
    val enemy = new Enemy("Enemigo", 100, 10, 10, 5)
    val wand = new Wand("Varita", 10, 5, 30)
    
    magician.addToInventory(wand)
    magician.equipWeapon(wand)
    
    intercept[IllegalArgumentException]{
      new Thunder().castOnUnit(magician, enemy)
    }
    assertEquals(enemy.healthPoints, 100)
  }
}