package cl.uchile.dcc
package modelTest.actionsTest.itemActionTest

import model.actions.actionTypes.{Attack, ConsumePotion, EquipWeapon, Thunder}

import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}
import cl.uchile.dcc.model.items.potions.potionTypes.{Healing, MagicStrength, RestoreMana}
import cl.uchile.dcc.model.items.weapons.weaponType.{Bow, Sword, Wand}
import munit.FunSuite

class ConsumePotionTest extends FunSuite:
  val MyConsumePotion : ConsumePotion = new ConsumePotion
  val MyHealingPotion : Healing = new Healing
  val MyManaPotion : RestoreMana = new RestoreMana
  val MyMagicStrengthPotion : MagicStrength = new MagicStrength
  val MyAttack : Attack = new Attack
  val MyThunder: Thunder = new Thunder
  val MyEquipWeapon : EquipWeapon = new EquipWeapon
  var MyWWCharacter: WhiteWizard = null
  var MyBWCharacter: BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyWWCharacter = new WhiteWizard(100,0,100,100)
    MyBWCharacter = new BlackWizard(100,0,100,50)
  }

  test("ConsumePotion innit works"){
    assertEquals(MyConsumePotion.Name,"ConsumePotion")
  }
  test("Healing Potion works"){
    val MyBow : Bow = new Bow(50,10,MyWWCharacter)
    MyWWCharacter.doAction(MyEquipWeapon,MyBow)
    MyWWCharacter.doAction(MyAttack,MyBWCharacter)
    MyBWCharacter.doAction(MyConsumePotion,MyHealingPotion)
    assertEquals(MyBWCharacter.HP,70)
  }
  test("ManaPotion Potion works") {
    val MyWand: Wand = new Wand(50,10,MyBWCharacter,100)
    MyBWCharacter.doAction(MyEquipWeapon,MyWand)
    MyBWCharacter.doAction(MyThunder,MyWWCharacter)
    MyBWCharacter.doAction(MyConsumePotion,MyManaPotion)
    assertEquals(MyBWCharacter.Mana,45)
    MyWWCharacter.doAction(MyConsumePotion,MyManaPotion)
    assertEquals(MyWWCharacter.Mana,100)
  }
  test("MagicStrength Potion works") {

  }
  test("Strength Potion works"){

  }

