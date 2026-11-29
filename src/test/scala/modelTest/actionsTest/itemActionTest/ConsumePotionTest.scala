package cl.uchile.dcc
package modelTest.actionsTest.itemActionTest

import model.actions.actionTypes.ConsumePotion

import munit.FunSuite

class ConsumePotionTest extends FunSuite:
  test("ConsumePotion innit works"){
    val MyConsumePotion : ConsumePotion = new ConsumePotion
    assertEquals(MyConsumePotion.Name,"ConsumePotion")
  }
