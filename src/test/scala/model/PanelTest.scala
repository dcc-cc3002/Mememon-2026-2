package cl.uchile.dcc
package model

import munit.FunSuite
import model.units.Knight

class PanelTest extends FunSuite {
  test("El panel puede agregar unidades") {
    val panel = new Panel()
    val knight = new Knight("Caballero", 100, 10, 5)

    panel.addUnit(knight, 0, 0)

    assert(panel.allUnits.contains(knight))
  }

  test("El panel puede mover unidades") {
    val panel = new Panel()
    val knight = new Knight("Caballero", 100, 10, 5)

    panel.addUnit(knight, 0, 0)
    panel.moveUnit(knight, 0, 1)

    assertEquals(panel.positionOf(knight), Some((0, 1)))
  }

  test("El panel puede remover unidades") {
    val panel = new Panel()
    val knight = new Knight("Caballero", 100, 10, 5)

    panel.addUnit(knight, 0, 0)
    panel.removeUnit(knight)

    assert(!panel.allUnits.contains(knight))
  }
  
  test("El panel rechaza posiciones ocupadas"){
    val panel = new Panel()
    val first = new Knight("Primero", 100, 10, 5)
    val second = new Knight("Segundo", 100, 10, 5)
    
    panel.addUnit(first, 0, 0)
    intercept[IllegalArgumentException]{
      panel.addUnit(second, 0, 0)
    }
  }
  
  test("Panel rechaza posiciones inválidas"){
    val panel = new Panel()
    val knight = new Knight("Caballero", 100, 10, 5)
    
    intercept[IllegalArgumentException]{
      panel.addUnit(knight, -1, 0)
    }
  }
  
  test("Panel rechaza movimientos muy lejanos"){
    val panel = new Panel()
    val knight = new Knight("Caballero", 100, 10, 5)
    
    panel.addUnit(knight, 0, 0)
    
    intercept[IllegalArgumentException]{
      panel.moveUnit(knight, 2, 2)
    }
  }
}