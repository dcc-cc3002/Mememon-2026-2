package cl.uchile.dcc
package modelTest.actionsTest.magicActionsTest

import model.actions.actionTypes.Purify

import munit.FunSuite

class PurifyTest extends FunSuite:
  test("Purify innit works"){
    val MyPurify : Purify = new Purify
    assertEquals(MyPurify.name,"Purify")
  }
