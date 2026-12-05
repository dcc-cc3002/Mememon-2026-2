package cl.uchile.dcc
package model.potions

import cl.uchile.dcc.model.units.WhiteMagician
import munit.FunSuite

class PotionTest extends FunSuite {
  test("Poción de sanación recupera el 20% de la vida"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new HealingPotion()
    knight.receiveAttack(50)
    potion.applyTo(knight)
    assertEquals(knight.healthPoints, 70)
  }
  test("Poción de fuerza aumenta la defensa"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new StrenghtPotion()
    portion.applyTo(knight)
    assertEquals(knight.effectiveDefensePoints, 11)
  }
  
  test("Poción de maná recupera maná"){
    val mage = new WhiteMagician("White", 100, 10, 5, 100)
    val potion = new ManaPotion()
    mage.useMana(50)
    potion.applyTo(mage)
    assertEquals(mage.manaPoints, 80)
  }
}