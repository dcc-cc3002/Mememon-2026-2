package cl.uchile.dcc
package modelTest.playerTest

import cl.uchile.dcc.model.player.Player
import munit.FunSuite

import scala.collection.mutable.ListBuffer

class PlayerTest extends FunSuite:
  test("Player innit works"){
    val MyPlayer : Player = new Player("Juan")
    assertEquals(MyPlayer.Name,"Juan")
    assertEquals(MyPlayer.IsDefeated,false)
    assertEquals(MyPlayer.ShowEntitiesList,ListBuffer.empty)
  }
