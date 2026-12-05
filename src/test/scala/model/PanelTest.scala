package cl.uchile.dcc
package model

import munit.FunSuite

class PanelTest extends FunSuite {
  test("El panel puede agregar unidades") {
    val panel = new Panel()
    val knight = new Knight("Knight", 100, 10, 5)

    panel.addUnit(knight, 0, 0)

    assert(panel.allUnits.contains(knight))
  }

  test("El panel puede mover unidades") {
    val panel = new Panel()
    val knight = new Knight("Knight", 100, 10, 5)

    panel.addUnit(knight, 0, 0)
    panel.moveUnit(knight, 0, 1)

    assertEquals(panel.positionOf(knight), Some((0, 1)))
  }

  test("El panel puede eliminar unidades") {
    val panel = new Panel()
    val knight = new Knight("Knight", 100, 10, 5)

    panel.addUnit(knight, 0, 0)
    panel.removeUnit(knight)

    assert(!panel.allUnits.contains(knight))
  }
}