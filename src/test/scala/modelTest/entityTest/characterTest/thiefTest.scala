package cl.uchile.dcc
package modelTest.entityTest.characterTest

import munit.FunSuite

class thiefTest extends FunSuite:
  test("Thief innit works"){
    val MyThief : Thief = new Thief("Thief",100,100,100)
    assertEquals(MyThief.Name,"Thief")
    assertEquals(MyThief.HP,100)
    assertEquals(MyThief.Defense,100)
    assertEquals(MyThief.Weight,100)
  }
