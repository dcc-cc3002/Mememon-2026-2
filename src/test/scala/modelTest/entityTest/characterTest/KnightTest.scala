package cl.uchile.dcc
package modelTest.entityTest.characterTest

import cl.uchile.dcc.model.entities.characters.characterTypes.Knight
import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class KnightTest extends FunSuite:
  test("knight innit works"){
    val MyKnight : Knight = new Knight("Knight",100,100,100)
    assertEquals(MyKnight.Name,"Knight")
    assertEquals(MyKnight.HP,100)
    assertEquals(MyKnight.Defense,100)
    assertEquals(MyKnight.Weight,100)
    assertEquals(MyKnight.getWeaponSlot, None)
    assertEquals(MyKnight.getInventory, mutable.LinkedHashSet.empty[Item])
  }
