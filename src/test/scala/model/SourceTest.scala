package cl.uchile.dcc
package model

import model.actions.Action
import munit.FunSuite

class SourceTest extends FunSuite {
  class TestAction extends Action {
    var executed = false

    override def id: String = "test"

    override def doAction(source: Source, target: Target): Unit = {
      executed = true
    }
  }

  class TestSource extends Source {
    val testAction = new TestAction

    override def name: String = "TestSource"
    override def actions: List[Action] = {
      List(testAction)
    }
  }
  test("Source encuentra alguna acción"){
    val source = new TestSource
    assert(source.getAction("test").isDefined)
  }
  test("Source ejecuta alguna acción"){
    val source = new TestSource
    source.executeAction("test", new Target {})
    assert(source.testAction.executed)
  }

  test("Source retorna None para acciones desconocidas"){
    val source = new TestSource
    assertEquals(source.getAction("desconocida"), None)
  }

  test("Source rechaza la ejec. de una acción desconocida"){
    val source = new TestSource
    intercept[IllegalArgumentException]{
      source.executeAction("desconocida", new Target {})
    }
  }
}