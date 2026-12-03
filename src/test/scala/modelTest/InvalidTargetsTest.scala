package cl.uchile.dcc
package modelTest

import model.actions.Action
import model.actions.actionTypes.*
import model.entities.Entity
import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.{InvalidInput, InvalidPanelToMove, InvalidSpell}
import model.interactions.Target
import model.items.potions.Potion
import model.items.weapons.weaponType.{Staff, Sword}
import model.map.Panel

import cl.uchile.dcc.model.items.potions.potionTypes.Healing
import munit.FunSuite

class InvalidTargetsTest extends FunSuite:
  var myKnight: Knight = null
  var myThief: Thief = null
  var myArcher: Archer = null
  var myWW: WhiteWizard = null
  var myBW: BlackWizard = null
  var myEnemy: Enemy = null

  override def beforeEach(context: BeforeEach): Unit =
    myKnight = new Knight(100, 10, 10)
    myThief = new Thief(100, 10, 10)
    myArcher = new Archer(100, 10, 10)
    myWW = new WhiteWizard(100, 10, 10, 100)
    myBW = new BlackWizard(100, 10, 10, 100)
    myEnemy = new Enemy(30, 200, 5, 10)

  def allCharacters: List[Character] = List(myKnight, myThief, myArcher, myWW, myBW)

  def allSources: List[Entity] = List(myKnight, myThief, myArcher, myWW, myBW, myEnemy)

  def assertAllFail(sources: List[Entity], action: Action, target: Target): Unit =
    for source <- sources do
      intercept[InvalidInput] { source.doAction(action, target) }

  test("Items cannot be attacked, equipped as potions, moved into, or unequipped"):
    val potion = new Healing
    assertAllFail(allSources, new Attack, potion)
    assertAllFail(allCharacters, new EquipWeapon, potion)
    assertAllFail(allSources, new Move, potion)
    assertAllFail(allCharacters, new UnequipWeapon, potion)

  test("Weapons cannot be consumed as potions"):
    assertAllFail(allCharacters, new ConsumePotion, new Sword(10, 5, Some(myKnight)))

  test("Spells cannot target items"):
    myWW.doAction(new EquipWeapon, new Staff(10, 5, Some(myWW), 20))
    myBW.doAction(new EquipWeapon, new Staff(10, 5, Some(myBW), 20))
    val potion = new Healing
    intercept[InvalidInput] { myWW.doAction(new Heal, potion) }
    intercept[InvalidInput] { myWW.doAction(new Purify, potion) }
    intercept[InvalidInput] { myBW.doAction(new Meteorite, potion) }
    intercept[InvalidInput] { myBW.doAction(new Thunder, potion) }

  test("Units cannot be equipped or consumed"):
    assertAllFail(allCharacters, new EquipWeapon, myEnemy)
    assertAllFail(allCharacters, new ConsumePotion, myEnemy)

  test("Units cannot be used as a position to move into"):
    for source <- allSources do
      intercept[InvalidPanelToMove] { source.doAction(new Move, myKnight) }

  test("Panels cannot be attacked, equipped, consumed, or unequipped"):
    val panel = new Panel(0, 0)
    assertAllFail(allSources, new Attack, panel)
    assertAllFail(allCharacters, new EquipWeapon, panel)
    assertAllFail(allCharacters, new ConsumePotion, panel)
    assertAllFail(allCharacters, new UnequipWeapon, panel)

  test("Non-area spells cannot target panels"):
    myWW.doAction(new EquipWeapon, new Staff(10, 5, Some(myWW), 20))
    myBW.doAction(new EquipWeapon, new Staff(10, 5, Some(myBW), 20))
    val panel = new Panel(0, 0)
    intercept[InvalidInput] { myWW.doAction(new Heal, panel) }
    intercept[InvalidInput] { myWW.doAction(new Purify, panel) }
    intercept[InvalidInput] { myBW.doAction(new Thunder, panel) }

  test("Units cannot receive Meteorite directly instead of a Panel"):
    myBW.doAction(new EquipWeapon, new Staff(10, 5, Some(myBW), 20))
    intercept[InvalidSpell] { myBW.doAction(new Meteorite, myEnemy) }
    intercept[InvalidSpell] { myBW.doAction(new Meteorite, myKnight) }
