package cl.uchile.dcc
package modelTest.entityTest.characterTest

import model.entities.characters.characterTypes.WhiteWizard

import munit.FunSuite

class BlackWizardTest extends FunSuite:
  test("BlackWizard innit works"){
    val MyBlackWizard : BlackWizard = new BlackWizard("BlackWizard",100,100,100,100)
    assertEquals(MyBlackWizard.Name,"BlackWizard")
    assertEquals(MyBlackWizard.HP,100)
    assertEquals(MyBlackWizard.Defense,100)
    assertEquals(MyBlackWizard.Weight,100)
    assertEquals(MyBlackWizard.Mana,100)
  }
