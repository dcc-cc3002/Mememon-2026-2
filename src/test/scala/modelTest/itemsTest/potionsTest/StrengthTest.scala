package cl.uchile.dcc
package modelTest.itemsTest.potionsTest

import cl.uchile.dcc.model.items.potions.potionTypes.Strength
import munit.FunSuite

class StrengthTest extends FunSuite:
  test("Strength innit works"){
    val MyAction : Strength = new Strength("Strength")
    assertEquals(MyAction.Name, "Strength" )
  }
