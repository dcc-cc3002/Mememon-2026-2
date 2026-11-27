package cl.uchile.dcc
package modelTest.entityTest.characterTest

import munit.FunSuite

class archerTest extends FunSuite:
  test("archer innit works"){
    val MyArcher : Archer = new Archer("Archer",100,100,100)
    assertEquals(MyArcher.Name,"Archer")
    assertEquals(MyArcher.HP,100)
    assertEquals(MyArcher.Defense,100)
    assertEquals(MyArcher.Weight,100)
  }
