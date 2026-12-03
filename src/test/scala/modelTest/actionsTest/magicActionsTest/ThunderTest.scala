package cl.uchile.dcc
package modelTest.actionsTest.magicActionsTest

import model.actions.actionTypes.Thunder

import munit.FunSuite

class ThunderTest extends FunSuite:
  test("Thunder innit works"){
    val MyThunder : Thunder = new Thunder
    assertEquals(MyThunder.name,"Thunder")
  }
