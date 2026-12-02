package cl.uchile.dcc
package modelTest

import model.actions.Action
import model.actions.actionTypes.*
import model.entities.Entity
import model.entities.characters.DefaultCharacter
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.{InvalidInput, InvalidPanelToMove}
import model.interactions.Target
import model.items.potions.Potion
import model.items.weapons.weaponType.{Staff, Sword}
import model.map.Panel

import munit.FunSuite

class InvalidTargetsTest extends FunSuite:
  var MyKnight: Knight = null
  var MyThief: Thief = null
  var MyArcher: Archer = null
  var MyWW: WhiteWizard = null
  var MyBW: BlackWizard = null
  var MyEnemy: Enemy = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyKnight = new Knight(100, 10, 10)
    MyThief = new Thief(100, 10, 10)
    MyArcher = new Archer(100, 10, 10)
    MyWW = new WhiteWizard(100, 10, 10, 100)
    MyBW = new BlackWizard(100, 10, 10, 100)
    MyEnemy = new Enemy(30, 200, 5, 10)
  }

  def AllCharacters: List[DefaultCharacter] = List(MyKnight, MyThief, MyArcher, MyWW, MyBW)

  def AllSources: List[Entity] = List(MyKnight, MyThief, MyArcher, MyWW, MyBW, MyEnemy)

  def AssertAllFail(sources: List[Entity], action: Action, target: Target): Unit = {
    for source <- sources do {
      intercept[InvalidInput] { source.doAction(action, target) }
    }
  }

  test("Items cannot be attacked, equipped as other items, moved into or unequipped"){
    val MyPotion = new Potion("Plain")
    AssertAllFail(AllSources, new Attack, MyPotion)
    AssertAllFail(AllCharacters, new EquipWeapon, MyPotion)
    AssertAllFail(AllSources, new Move, MyPotion)
    AssertAllFail(AllCharacters, new UnequipWeapon, MyPotion)
  }

  test("Weapons and plain potions cannot be consumed"){
    AssertAllFail(AllCharacters, new ConsumePotion, new Sword(10, 5, MyKnight))
    AssertAllFail(AllCharacters, new ConsumePotion, new Potion("Plain"))
  }

  test("Spells cannot target items"){
    MyWW.doAction(new EquipWeapon, new Staff(10, 5, MyWW, 20))
    MyBW.doAction(new EquipWeapon, new Staff(10, 5, MyBW, 20))
    val MyPotion = new Potion("Plain")
    intercept[InvalidInput] { MyWW.doAction(new Heal, MyPotion) }
    intercept[InvalidInput] { MyWW.doAction(new Purify, MyPotion) }
    intercept[InvalidInput] { MyBW.doAction(new Meteorite, MyPotion) }
    intercept[InvalidInput] { MyBW.doAction(new Thunder, MyPotion) }
  }

  test("Units cannot be equipped or consumed"){
    AssertAllFail(AllCharacters, new EquipWeapon, MyEnemy)
    AssertAllFail(AllCharacters, new ConsumePotion, MyEnemy)
  }

  test("Units cannot be used as a position to move into"){
    for source <- AllSources do {
      intercept[InvalidPanelToMove] { source.doAction(new Move, MyKnight) }
    }
  }

  test("Panels cannot be attacked, equipped, consumed or unequipped"){
    val MyPanel = new Panel(0, 0)
    AssertAllFail(AllSources, new Attack, MyPanel)
    AssertAllFail(AllCharacters, new EquipWeapon, MyPanel)
    AssertAllFail(AllCharacters, new ConsumePotion, MyPanel)
    AssertAllFail(AllCharacters, new UnequipWeapon, MyPanel)
  }

  test("Spells cannot target panels"){
    MyWW.doAction(new EquipWeapon, new Staff(10, 5, MyWW, 20))
    MyBW.doAction(new EquipWeapon, new Staff(10, 5, MyBW, 20))
    val MyPanel = new Panel(0, 0)
    intercept[InvalidInput] { MyWW.doAction(new Heal, MyPanel) }
    intercept[InvalidInput] { MyWW.doAction(new Purify, MyPanel) }
    intercept[InvalidInput] { MyBW.doAction(new Meteorite, MyPanel) }
    intercept[InvalidInput] { MyBW.doAction(new Thunder, MyPanel) }
  }
