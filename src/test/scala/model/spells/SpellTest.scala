package cl.uchile.dcc
package model.spells

import munit.FunSuite

class SpellTest extends munit.FunSuite {
  test("Trueno consume maná y causa daño"){
    val mage = new BlackMagician("Black", 100, 10, 5, 100)
    val enemy = new Enemy("Goblin", 100, 0, 10, 5)

    mage.equipWeapon(new Wand())
    val spell = new Thunder()

    spell.cast(mage, enemy)

    assertEquals(mage.manaPoints, 80)
    assert(enemy.healthPoints < 100)
  }

  test("Meteor afecta a las unidades del panel objetivo") {
    val mage = new BlackMagician("Black", 100, 10, 5, 100)
    val enemy = new Enemy("Goblin", 100, 0, 10, 5)
    val panel = new model.Panel()

    mage.equipWeapon(new Wand())
    panel.addUnit(enemy, 0, 0)

    val spell = new Meteor()
    spell.cast(mage, panel)

    assert(enemy.healthPoints < 100)
  }

  test("HealingSpell recupera vida") {
    val mage = new WhiteMagician("White", 100, 10, 5, 100)
    val target = new Knight("Knight", 100, 10, 5)

    mage.equipWeapon(new Wand())
    target.receiveAttack(50)

    val spell = new HealingSpell()
    spell.cast(mage, target)

    assert(target.healthPoints > 50)
  }

  test("Purification causa daño a un enemigo") {
    val mage = new WhiteMagician("White", 100, 10, 5, 100)
    val enemy = new Enemy("Goblin", 100, 0, 10, 5)

    mage.equipWeapon(new Wand())

    val spell = new Purification()
    spell.cast(mage, enemy)

    assert(enemy.healthPoints < 100)
  }
}