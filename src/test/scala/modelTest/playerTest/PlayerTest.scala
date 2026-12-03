package cl.uchile.dcc
package modelTest.playerTest

import cl.uchile.dcc.model.actions.actionTypes.Attack
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.items.potions.potionTypes.Healing
import cl.uchile.dcc.model.player.Player
import munit.FunSuite

import scala.collection.mutable.ListBuffer

class PlayerTest extends FunSuite:
  test("Player init works and tracks entities and items"):
    val player = new Player("Juan")
    assertEquals(player.name, "Juan")
    assert(!player.isDefeated)
    assertEquals(player.entitiesList, List.empty)
    assertEquals(player.itemsList, List.empty)

    val potion = new Healing
    player.addItem(potion)
    assertEquals(player.itemsList, List(potion))
    player.removeItem(potion)
    assertEquals(player.itemsList, List.empty)

  test("Player is defeated when all summoned entities reach 0 HP"):
    val player = new Player("Juan")
    val unit = new Enemy(10, 20, 0, 10)
    val attacker = new Enemy(50, 100, 0, 10)
    player.summon(unit)
    assert(!player.isDefeated)

    attacker.doAction(new Attack, unit)
    assert(player.isDefeated)
    player.buryEntity(unit)
    assertEquals(player.entitiesList, List.empty)
