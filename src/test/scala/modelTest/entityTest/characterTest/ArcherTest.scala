package cl.uchile.dcc
package modelTest.entityTest.characterTest

import cl.uchile.dcc.model.entities.characters.characterTypes.Archer
import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class ArcherTest extends FunSuite:
  test("archer innit works"){
    val MyArcher : Archer = new Archer("Archer",100,100,100)
    assertEquals(MyArcher.Name,"Archer")
    assertEquals(MyArcher.HP,100)
    assertEquals(MyArcher.Defense,100)
    assertEquals(MyArcher.Weight,100)
    assertEquals(MyArcher.getWeaponSlot, None)
    assertEquals(MyArcher.getInventory,mutable.LinkedHashSet.empty[Item])
  }
