package cl.uchile.dcc
package modelTest.mapTest

import model.map.{Panel, PanelMap}

import munit.FunSuite

class PanelMapTest extends FunSuite:
  test("PanelMap innit works"){
    val MyMap : PanelMap = new PanelMap(2,2)
    assertEquals(MyMap.MaxX,2)
    assertEquals(MyMap.MaxY,2)

    //assert of similar Panels
    val TestingPanel : Panel = new Panel(1,1)
    assertEquals(MyMap.ShowPanel(1,1).x,TestingPanel.x)
    assertEquals(MyMap.ShowPanel(1,1).y,TestingPanel.y)
    //assert of neighbors for panel(1,1)
    assertEquals(MyMap.ShowPanel(1,1).North,None)
    assertEquals(MyMap.ShowPanel(1,1).East,None)
    assertNotEquals(MyMap.ShowPanel(1,1).West,None)
    assertNotEquals(MyMap.ShowPanel(1,1).South,None)
  }
