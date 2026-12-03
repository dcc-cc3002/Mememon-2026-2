package cl.uchile.dcc
package modelTest.entityTest.characterTest

import cl.uchile.dcc.model.entities.characters.characterTypes.Archer
import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class ArcherTest extends FunSuite:
  test("archer innit works"){
    val MyArcher : Archer = new Archer(100,100,100)
    assertEquals(MyArcher.name,"Archer")
    assertEquals(MyArcher.hp,100)
    assertEquals(MyArcher.defense,100)
    assertEquals(MyArcher.weight,100)
    assertEquals(MyArcher.weaponSlot, None)
    assert(MyArcher.inventory.isEmpty)  }
