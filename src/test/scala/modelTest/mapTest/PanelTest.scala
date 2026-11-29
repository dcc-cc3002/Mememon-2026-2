package cl.uchile.dcc
package modelTest.mapTest

import model.map.Panel

import munit.FunSuite

class PanelTest extends FunSuite:
  test("Panel innit Works"){
    val MyPanel : Panel = new Panel(0,0)
    assertEquals(MyPanel.x,0)
    assertEquals(MyPanel.y,0)
    assertEquals(MyPanel.ShowEntities,List.empty)
    assertEquals(MyPanel.East,None)
    assertEquals(MyPanel.North,None)
    assertEquals(MyPanel.West,None)
    assertEquals(MyPanel.South,None)
  }