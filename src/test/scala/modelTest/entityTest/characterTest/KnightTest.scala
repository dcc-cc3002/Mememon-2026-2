package cl.uchile.dcc
package modelTest.entityTest.characterTest

import cl.uchile.dcc.model.entities.characters.characterTypes.Knight
import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class KnightTest extends FunSuite:
  test("knight innit works"){
    val MyKnight : Knight = new Knight(100,100,100)
    assertEquals(MyKnight.name,"Knight")
    assertEquals(MyKnight.hp,100)
    assertEquals(MyKnight.defense,100)
    assertEquals(MyKnight.weight,100)
    assertEquals(MyKnight.weaponSlot, None)
    assert(MyKnight.inventory.isEmpty)
  }
