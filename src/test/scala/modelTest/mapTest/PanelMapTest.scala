package cl.uchile.dcc
package modelTest.mapTest

import model.map.{Panel, PanelMap}

import munit.FunSuite

class PanelMapTest extends FunSuite:
  test("PanelMap init wires neighbors properly"):
    val map = new PanelMap(2, 2)
    assertEquals(map.maxX, 2)
    assertEquals(map.maxY, 2)

    val topRight = map.panelAt(1, 1)
    assertEquals(topRight.x, 1)
    assertEquals(topRight.y, 1)
    assertEquals(topRight.north, None)
    assertEquals(topRight.east, None)
    assertNotEquals(topRight.west, None)
    assertNotEquals(topRight.south, None)
