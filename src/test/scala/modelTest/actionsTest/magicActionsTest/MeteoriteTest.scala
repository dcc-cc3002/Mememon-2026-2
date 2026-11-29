package cl.uchile.dcc
package modelTest.actionsTest.magicActionsTest

import model.actions.actionTypes.Meteorite

import munit.FunSuite

class MeteoriteTest extends FunSuite:
  test("Meteorite innit works"){
    val MyMeteorite : Meteorite = new Meteorite
    assertEquals(MyMeteorite.Name,"Meteorite")
  }
