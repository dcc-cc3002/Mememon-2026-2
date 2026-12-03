package cl.uchile.dcc
package modelTest.mapTest

import model.map.Panel

import munit.FunSuite

class PanelTest extends FunSuite:
  test("Panel init works"):
    val panel = new Panel(0, 0)
    assertEquals(panel.x, 0)
    assertEquals(panel.y, 0)
    assertEquals(panel.entities, List.empty)
    assertEquals(panel.east, None)
    assertEquals(panel.north, None)
    assertEquals(panel.west, None)
    assertEquals(panel.south, None)
