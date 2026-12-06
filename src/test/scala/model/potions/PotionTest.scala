package cl.uchile.dcc
package model.potions

import model.units.{WhiteMagician, Knight}
import munit.FunSuite


class PotionTest extends FunSuite {
  test("Poción de sanación recupera el 20% de la vida"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new HealingPotion("Curación")
    
    knight.receiveMagicDamage(50)
    knight.addToInventory(potion)
    knight.consumePotion(potion)
    
    assertEquals(knight.healthPoints, 70)
  }
  test("Poción de fuerza aumenta la fuerza(xd)"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new StrenghtPotion("Fuerza")
    
    knight.addToInventory(potion)
    knight.consumePotion(potion)
    
    assertEquals(knight.effectiveDefensePoints, 11)
  }
  
  test("Poción de maná recupera maná"){
    val mage = new WhiteMagician("White", 100, 10, 5, 100)
    val potion = new ManaPotion("Maná")
    
    mage.useMana(50)
    mage.addToInventory(potion)
    mage.consumePotion(potion)
    
    assertEquals(mage.manaPoints, 80)
  }
  
  test("Poción de fuerza mágica aumenta el daño mágico"){
    val magician = new WhiteMagician("White", 100, 10, 5, 100)
    val potion = new MagicStrenghtPotion("FuerzaMágica")

    magician.addToInventory(potion)
    magician.consumePotion(potion)

    assertEquals(magician.consumeMagicStrenghtBonus(), 0.5)
    assertEquals(magician.consumeMagicStrenghtBonus(), 0.0)
  }
  
  test("No se puede consunir una poción fuera del inventario"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new HealingPotion("Curación")
    
    intercept[IllegalArgumentException]{
      knight.consumePotion(potion)
    }
  }
  
  test("Un personaje común no puede usar posción de maná"){
    val knight = new Knight("Caballero", 100, 10, 5)
    val potion = new ManaPotion("Maná")
    
    knight.addToInventory(potion)
    intercept[IllegalArgumentException]{
      knight.consumePotion(potion)
    }
  }
}