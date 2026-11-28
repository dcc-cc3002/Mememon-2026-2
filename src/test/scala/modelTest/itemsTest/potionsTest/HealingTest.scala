package cl.uchile.dcc
package modelTest.itemsTest.potionsTest

import cl.uchile.dcc.model.items.potions.potionTypes.Healing
import munit.FunSuite

class HealingTest extends FunSuite:
  test("Healing innit works"){
    val MyAction : Healing = new Healing("Healing")
    assertEquals(MyAction.Name, "Healing" )
  }
