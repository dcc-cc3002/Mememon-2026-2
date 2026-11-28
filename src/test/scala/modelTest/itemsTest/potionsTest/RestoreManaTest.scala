package cl.uchile.dcc
package modelTest.itemsTest.potionsTest

import cl.uchile.dcc.model.items.potions.potionTypes.RestoreMana
import munit.FunSuite

class RestoreManaTest extends FunSuite:
  test("RestoreMana innit works"){
    val MyAction : RestoreMana = new RestoreMana("RestoreMana")
    assertEquals(MyAction.Name, "RestoreMana" )
  }
