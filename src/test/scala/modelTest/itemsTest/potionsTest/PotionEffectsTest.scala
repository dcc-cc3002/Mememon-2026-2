package cl.uchile.dcc
package modelTest.itemsTest.potionsTest

import model.actions.actionTypes.{Attack, ConsumePotion}
import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.InvalidInput
import model.items.potions.potionTypes.{Healing, MagicStrength, RestoreMana, Strength}

import munit.FunSuite

class PotionEffectsTest extends FunSuite:
  val consume = new ConsumePotion
  var myKnight: Knight = null
  var myThief: Thief = null
  var myArcher: Archer = null
  var myWW: WhiteWizard = null
  var myBW: BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit =
    myKnight = new Knight(100, 20, 10)
    myThief = new Thief(100, 20, 10)
    myArcher = new Archer(100, 20, 10)
    myWW = new WhiteWizard(100, 20, 10, 100)
    myBW = new BlackWizard(100, 20, 10, 100)

  def allCharacters: List[Character] = List(myKnight, myThief, myArcher, myWW, myBW)

  test("A healing potion restores 20% of maximum HP without exceeding maxHp"):
    val enemy = new Enemy(60, 100, 0, 10)
    for character <- allCharacters do
      enemy.doAction(new Attack, character)
      assertEquals(character.hp, 60)
      character.doAction(consume, new Healing)
      assertEquals(character.hp, 80)
      character.doAction(consume, new Healing)
      character.doAction(consume, new Healing)
      assertEquals(character.hp, 100)

  test("A strength potion increases defense by 15%"):
    for character <- allCharacters do
      character.doAction(consume, new Strength)
      assertEquals(character.defense, (20 * 1.15).toInt)

  test("A magic strength potion empowers the next spell of a wizard"):
    myWW.doAction(consume, new MagicStrength)
    myBW.doAction(consume, new MagicStrength)
    assert(myWW.empoweredSpell)
    assert(myBW.empoweredSpell)

  test("A mana potion restores 30% of max mana without exceeding maxMana"):
    val wizard = new BlackWizard(100, 0, 10, 100)
    wizard.discountMana(50)
    wizard.doAction(consume, new RestoreMana)
    assertEquals(wizard.mana, 80)
    wizard.doAction(consume, new RestoreMana)
    assertEquals(wizard.mana, 100)

  test("Magic potions cannot be used by non-magic characters"):
    for character <- List(myKnight, myThief, myArcher) do
      intercept[InvalidInput] { character.doAction(consume, new MagicStrength) }
      intercept[InvalidInput] { character.doAction(consume, new RestoreMana) }
