package cl.uchile.dcc
package modelTest.entityTest.characterTest

import cl.uchile.dcc.model.entities.characters.characterTypes.Thief
import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class ThiefTest extends FunSuite:
  test("Thief innit works"){
    val MyThief : Thief = new Thief(100,100,100)
    assertEquals(MyThief.name,"Thief")
    assertEquals(MyThief.hp,100)
    assertEquals(MyThief.defense,100)
    assertEquals(MyThief.weight,100)
    assertEquals(MyThief.weaponSlot, None)
    assert(MyThief.inventory.isEmpty)
  }
