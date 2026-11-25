package cl.uchile.dcc
package model.units

import model.actions.{Attack, EquipWeapon}
import model.exceptions.InvalidActionException
import model.usable.{Sword, Weapon}

class UnequipTest extends munit.FunSuite:
  var sword: Option[Weapon] = None
  var knight: Option[Knight] = None

  override def beforeEach(context: BeforeEach): Unit = {
    sword = Some(new Sword("Sword", 30, 10, None))
    knight = Some(new Knight("Juan", 100, 10, 50, None, List(sword.get)))
    knight.get.doAction(new EquipWeapon("Equip weapon", List(sword.get)), sword.get)
  }

  // Partition tests
  test("A character can unequip its weapon"):
    assertEquals(knight.get.unequip(), true)
    assertEquals(knight.get.weapon, None)

  test("The unequipped weapon no longer has an owner"):
    knight.get.unequip()
    assertEquals(sword.get.owner, None)

  test("The unequipped weapon stays in the inventory"):
    knight.get.unequip()
    assertEquals(knight.get.utilities, List(sword.get))

  test("Unequipping a weapon updates the maximum of the action bar"):
    assertEquals(knight.get.maxActionBar, 55.0)
    knight.get.unequip()
    assertEquals(knight.get.maxActionBar, 50.0)

  test("A character cannot attack after unequipping its weapon"):
    val enemy = new Enemy("Goblin", 100, 25, 10, 40)
    knight.get.unequip()
    var exceptionThrown = false
    try {
      knight.get.doAction(new Attack("Attack"), enemy)
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)
    assertEquals(enemy.health, 100)

  // Edge case tests
  test("A character without a weapon cannot unequip"):
    val unarmed = new Knight("Pedro", 100, 10, 50, None, Nil)
    var exceptionThrown = false
    try {
      unarmed.unequip()
    } catch {
      case e: InvalidActionException => exceptionThrown = true
    }
    assertEquals(exceptionThrown, true)