package cl.uchile.dcc
package modelTest.actionsTest.normalActionTest

import cl.uchile.dcc.model.actions.actionTypes.Move
import munit.FunSuite

class MoveTest extends FunSuite:
  test("Move innit works"){
    val MyMove : Move = new Move
    assertEquals(MyMove.Name,"Move")
  }
