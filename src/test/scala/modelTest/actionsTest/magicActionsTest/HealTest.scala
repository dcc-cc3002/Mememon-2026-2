package cl.uchile.dcc
package modelTest.actionsTest.magicActionsTest

import cl.uchile.dcc.model.actions.actionTypes.Heal
import munit.FunSuite

class HealTest extends FunSuite:
  test("Heal innit works"){
    val MyHeal : Heal = new Heal
    assertEquals(MyHeal.Name,"Heal")
  }
