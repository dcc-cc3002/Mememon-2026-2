package cl.uchile.dcc
package modelTest.entityTest.characterTest

import cl.uchile.dcc.model.entities.characters.characterTypes.Thief
import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class ThiefTest extends FunSuite:
  test("Thief innit works"){
    val MyThief : Thief = new Thief("Thief",100,100,100)
    assertEquals(MyThief.Name,"Thief")
    assertEquals(MyThief.HP,100)
    assertEquals(MyThief.Defense,100)
    assertEquals(MyThief.Weight,100)
    assertEquals(MyThief.getWeaponSlot, None)
    assertEquals(MyThief.getInventory, mutable.LinkedHashSet.empty[Item])
  }
