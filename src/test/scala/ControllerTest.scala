package cl.uchile.dcc

import cl.uchile.dcc.model.actions.actionTypes.{Attack, EquipWeapon}
import cl.uchile.dcc.model.entities.characters.characterTypes.Knight
import cl.uchile.dcc.model.items.weapons.weaponType.Sword
import cl.uchile.dcc.model.turnScheduler.TurnScheduler
import munit.FunSuite


class ControllerTest extends FunSuite {
  var controller : GameController = null

  override def beforeEach(context: BeforeEach): Unit = controller = new GameController
  test("addEntity and GetNextTurn work") {
    val fast = new Knight(100, 10, 10)
    val slow = new Knight(100, 10, 30)
    controller.addEntity(fast)
    controller.addEntity(slow)
    controller.GetNextTurn(10)
    controller.GetNextTurn(10)
    assert(fast.ShowActionBar >= 0)
  }
  test("GetNextTurn don't get caught in recursion when there are no entities in game") {
    controller.GetNextTurn(10)
    assert(true) //Doesn't get caught in a loop
  }
  test("AvailableActions returns the available actions of the entity") {
    val knight = new Knight(100, 10, 10)
    val actions = controller.AvailableActions(knight)
    assertEquals(actions, knight.AvailableActions)
    assert(actions.nonEmpty)
  }
  test("executeAction works, even if there is a bad function/class") {
    val attacker = new Knight(100, 20, 10)
    val target = new Knight(100, 10, 10)

    val attack = new Attack

    controller.executeAction(attack, attacker, target)


    attacker.doAction(new EquipWeapon,new Sword(30, 5, Some(attacker)))
    controller.executeAction(attack, attacker, target)
    assert(target.HP < 100)
  }
  test("resetGame reboots the scheduler and clean the entities") {
    val controller = new GameController
    val knight = new Knight(100, 10, 10)

    controller.addEntity(knight)
    controller.GetNextTurn(10)

    controller.resetGame()

    controller.GetNextTurn(10)
    assertEquals(knight.ShowActionBar, 10)
  }
}