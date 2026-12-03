package cl.uchile.dcc
package modelTest.actionsTest.normalActionTest

import cl.uchile.dcc.model.actions.actionTypes.Attack
import munit.FunSuite

class AttackTest extends FunSuite:
  test("Attack innit works"){
    val MyAttack : Attack = new Attack
    assertEquals(MyAttack.name, "Attack")
  }
