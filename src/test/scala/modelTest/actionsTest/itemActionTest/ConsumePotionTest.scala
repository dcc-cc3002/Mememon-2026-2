package cl.uchile.dcc
package modelTest.actionsTest.itemActionTest

import model.actions.actionTypes.ConsumePotion

import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}
import cl.uchile.dcc.model.items.potions.potionTypes.{Healing, MagicStrength, RestoreMana}
import munit.FunSuite

class ConsumePotionTest extends FunSuite:
  var MyConsumePotion : ConsumePotion = null
  var MyHealingPotion : Healing = null
  var MyManaPotion : RestoreMana = null
  var MyMagicStrengthPotion : MagicStrength = null
  var MyWWCharacter : WhiteWizard = null
  var MyBWCharacter : BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit = {
    MyConsumePotion = new ConsumePotion
    MyHealingPotion = new Healing
    MyManaPotion = new RestoreMana
    MyMagicStrengthPotion = new MagicStrength
    MyWWCharacter = new WhiteWizard(100,0,100,100)
    MyBWCharacter = new BlackWizard(100,0,100,100)
  }

  test("ConsumePotion innit works"){
    assertEquals(MyConsumePotion.Name,"ConsumePotion")
  }
  test("Healing Potion works"){
    
  }
  test("ManaPotion Potion works") {
    
  }
  test("MagicStrength Potion works") {
    
  }
  test("Strength Potion works"){
    
  }
  
