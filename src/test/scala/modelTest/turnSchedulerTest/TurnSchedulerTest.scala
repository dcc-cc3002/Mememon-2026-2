package cl.uchile.dcc
package modelTest.turnSchedulerTest

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, Knight, Thief}
import cl.uchile.dcc.model.turnScheduler.TurnScheduler
import munit.FunSuite

import scala.collection.mutable.ListBuffer

class TurnSchedulerTest extends FunSuite:

  var MyTurnScheduler : TurnScheduler = null
  var MyKnight : Knight = null
  var MyThief : Thief = null
  var MyArcher : Archer = null

  override def beforeEach(context: BeforeEach): Unit =
    MyTurnScheduler = new TurnScheduler
    MyKnight = new Knight(10,10,10)
    MyThief = new Thief(20,5,5)
    MyArcher  = new Archer(10,10,8)

  test("TurnScheduler innit works") {
    assertEquals(MyTurnScheduler.ShowEntityList, ListBuffer.empty)
  }
  test("Adder works") {
    val ExpectedList: ListBuffer[Entity] = ListBuffer(MyKnight, MyThief, MyArcher)
    MyTurnScheduler.AddEntity(MyKnight)
    MyTurnScheduler.AddEntity(MyThief)
    MyTurnScheduler.AddEntity(MyArcher)
    assertEquals(MyTurnScheduler.ShowEntityList, ExpectedList)
  }
  test("Remover works") {
    val ExpectedList: ListBuffer[Entity] = ListBuffer(MyKnight, MyThief)
    MyTurnScheduler.AddEntity(MyKnight)
    MyTurnScheduler.AddEntity(MyThief)
    MyTurnScheduler.AddEntity(MyArcher)
    MyTurnScheduler.DeleteEntity(MyArcher)
    assertEquals(MyTurnScheduler.ShowEntityList, ExpectedList)
  }
  test("MaxBar works") {
    assertEquals(MyTurnScheduler.MaxBar(MyKnight), 10)
    assertEquals(MyTurnScheduler.MaxBar(MyArcher), 8)
  }
  test("CurrentBar and ResetBar works"){
    assertEquals(MyTurnScheduler.CurrentBar(MyKnight),0)
    MyKnight.AddBar(10)
    assertEquals(MyTurnScheduler.CurrentBar(MyKnight),10)
    MyTurnScheduler.ResetBar(MyKnight)
    assertEquals(MyTurnScheduler.CurrentBar(MyKnight), 0)
  }
  test("CompletedBar works"){
    MyTurnScheduler.AddEntity(MyKnight)
    MyTurnScheduler.AddEntity(MyThief)
    MyTurnScheduler.AddEntity(MyArcher)
    assertEquals(MyKnight.ShowActionBar,0)
    assertEquals(MyThief.ShowActionBar,0)
    assertEquals(MyArcher.ShowActionBar,0)
    MyTurnScheduler.AddAllBars(8)
    assert(MyTurnScheduler.CompletedBar(MyThief))
    assert(MyTurnScheduler.CompletedBar(MyArcher))
    assert(!MyTurnScheduler.CompletedBar(MyKnight))
  }
  test("CompletedEntities and CurrentTurn works"){
    MyTurnScheduler.AddEntity(MyKnight)
    MyTurnScheduler.AddEntity(MyThief)
    MyTurnScheduler.AddAllBars(50)
    val expectedList : ListBuffer[Entity] = ListBuffer(MyThief,MyKnight)
    assertEquals(MyTurnScheduler.CompletedEntities(),expectedList)
    assertEquals(MyTurnScheduler.CurrentTurn,MyThief)
  }
