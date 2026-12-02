package cl.uchile.dcc
package modelTest.itemsTest.potionsTest

import model.actions.actionTypes.{Attack, ConsumePotion}
import model.entities.characters.DefaultCharacter
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.InvalidInput
import model.items.potions.potionTypes.{Healing, MagicStrength, RestoreMana, Strength}

import munit.FunSuite

class PotionEffectsTest extends FunSuite:
  val MyConsume: ConsumePotion = new ConsumePotion
  var MyKnight: Knight = null
  var MyThief: Thief = null
  var MyArcher: Archer = null
  var MyWW: WhiteWizard = null
  var MyBW: BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyKnight = new Knight(100, 20, 10)
    MyThief = new Thief(100, 20, 10)
    MyArcher = new Archer(100, 20, 10)
    MyWW = new WhiteWizard(100, 20, 10, 100)
    MyBW = new BlackWizard(100, 20, 10, 100)
  }

  def AllCharacters: List[DefaultCharacter] = List(MyKnight, MyThief, MyArcher, MyWW, MyBW)

  test("A healing potion restores 20% of the maximum HP to every character"){
    val MyEnemy = new Enemy(60, 100, 0, 10)
    for character <- AllCharacters do {
      MyEnemy.doAction(new Attack, character)
      assertEquals(character.HP, 60)
      character.doAction(MyConsume, new Healing)
      assertEquals(character.HP, 80)
      character.doAction(MyConsume, new Healing)
      character.doAction(MyConsume, new Healing)
      assertEquals(character.HP, 100)
    }
  }

  test("A strength potion increases the defense of every character"){
    for character <- AllCharacters do {
      character.doAction(MyConsume, new Strength)
      assertEquals(character.Defense, (20 * 1.15).toInt)
    }
  }

  test("A magic strength potion empowers the next spell of a wizard"){
    MyWW.doAction(MyConsume, new MagicStrength)
    MyBW.doAction(MyConsume, new MagicStrength)
    assert(MyWW.EmpoweredSpell)
    assert(MyBW.EmpoweredSpell)
  }

  test("A mana potion restores 30% of the mana without exceeding the maximum"){
    val MyWizard = new BlackWizard(100, 0, 10, 100)
    MyWizard.discountMana(50)
    MyWizard.doAction(MyConsume, new RestoreMana)
    assertEquals(MyWizard.Mana, 80)
    MyWizard.doAction(MyConsume, new RestoreMana)
    assertEquals(MyWizard.Mana, 100)
    MyWW.discountMana(10)
    MyWW.doAction(MyConsume, new RestoreMana)
    assertEquals(MyWW.Mana, 100)
  }

  test("Magic potions cannot be used by non magic characters"){
    for character <- List(MyKnight, MyThief, MyArcher) do {
      intercept[InvalidInput] { character.doAction(MyConsume, new MagicStrength) }
      intercept[InvalidInput] { character.doAction(MyConsume, new RestoreMana) }
    }
  }

  test("Potions keep their names"){
    assertEquals(new Healing().Name, "Healing")
    assertEquals(new Strength().Name, "Strength")
    assertEquals(new MagicStrength().Name, "MagicStrength")
    assertEquals(new RestoreMana().Name, "RestoreMana")
  }

  test("An enemy can be healed and strengthened directly"){
    val MyEnemy = new Enemy(10, 100, 20, 10)
    val MyAttacker = new Enemy(50, 100, 0, 10)
    MyAttacker.doAction(new Attack, MyEnemy)
    assertEquals(MyEnemy.HP, 70)
    MyEnemy.HealedByPotion()
    assertEquals(MyEnemy.HP, 100)
    MyEnemy.increaseDefense()
    assertEquals(MyEnemy.Defense, (20 * 1.15).toInt)
  }
