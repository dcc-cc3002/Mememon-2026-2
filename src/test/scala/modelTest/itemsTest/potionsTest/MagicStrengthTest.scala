package cl.uchile.dcc
package modelTest.itemsTest.potionsTest

import cl.uchile.dcc.model.items.potions.potionTypes.MagicStrength
import munit.FunSuite

class MagicStrengthTest extends FunSuite:
  test("MagicStrength innit works"){
    val MyAction : MagicStrength = new MagicStrength("MagicStrength")
    assertEquals(MyAction.Name, "MagicStrength" )
  }
