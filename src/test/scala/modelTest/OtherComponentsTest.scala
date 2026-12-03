package cl.uchile.dcc
package modelTest

import model.entities.characters.characterTypes.Knight
import model.exceptions.DeadUnitException
import model.player.Player
import model.turnScheduler.TurnScheduler

import cl.uchile.dcc.model.entities.Entity
import munit.FunSuite

import scala.collection.mutable.ListBuffer

class OtherComponentsTest extends FunSuite:
  test("A new player is not defeated and has no entities"){
    val MyPlayer = new Player("Juan")
    assert(!MyPlayer.IsDefeated)
    assert(MyPlayer.ShowEntitiesList.isEmpty)
  }

  test("The action bar ignores non positive values"){
    val MyKnight = new Knight(100, 10, 10)
    MyKnight.AddBar(5)
    MyKnight.AddBar(0)
    MyKnight.AddBar(-3)
    assertEquals(MyKnight.ShowActionBar, 5)
  }

  test("Only entities with a full action bar are completed"){
    val MyScheduler = new TurnScheduler
    val Fast = new Knight(100, 10, 5)
    val Slow = new Knight(100, 10, 50)
    MyScheduler.AddEntity(Fast)
    MyScheduler.AddEntity(Slow)
    MyScheduler.AddAllBars(10)
    assertEquals(MyScheduler.CompletedEntities().toList, List(Fast))
    assertEquals(MyScheduler.CurrentTurn, Fast)
  }

  test("A dead unit exception keeps its message"){
    val MyException = new DeadUnitException("The unit is dead")
    assertEquals(MyException.getMessage, "The unit is dead")
  }

  test("The game controller can be created"){
    val MyController = new GameController
    assert(MyController != null)
  }
