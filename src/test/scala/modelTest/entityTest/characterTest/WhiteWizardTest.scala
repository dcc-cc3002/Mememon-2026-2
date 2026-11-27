package cl.uchile.dcc
package modelTest.entityTest.characterTest

import model.entities.characters.characterTypes.WhiteWizard

import munit.FunSuite

class WhiteWizardTest extends FunSuite:
  test("WhiteWizard innit works"){
    val MyWhiteWizard : WhiteWizard = new WhiteWizard("WhiteWizard",100,100,100,100)
    assertEquals(MyWhiteWizard.Name,"WhiteWizard")
    assertEquals(MyWhiteWizard.HP,100)
    assertEquals(MyWhiteWizard.Defense,100)
    assertEquals(MyWhiteWizard.Weight,100)
    assertEquals(MyWhiteWizard.Mana,100)
  }
