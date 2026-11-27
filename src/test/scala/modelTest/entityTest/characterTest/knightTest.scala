package cl.uchile.dcc
package modelTest.entityTest.characterTest

import munit.FunSuite

class knightTest extends FunSuite:
  test("knight innit works"){
    val MyKnight : Knight = new Knight("Knight",100,100,100)
    assertEquals(MyKnight.Name,"Knight")
    assertEquals(MyKnight.HP,100)
    assertEquals(MyKnight.Defense,100)
    assertEquals(MyKnight.Weight,100)
  }
