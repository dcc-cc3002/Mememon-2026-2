package cl.uchile.dcc
package modelTest.entityTest.characterTest

import model.entities.characters.characterTypes.WhiteWizard

import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class WhiteWizardTest extends FunSuite:
  test("WhiteWizard innit works"){
    val MyWhiteWizard : WhiteWizard = new WhiteWizard("WhiteWizard",100,100,100,100)
    assertEquals(MyWhiteWizard.Name,"WhiteWizard")
    assertEquals(MyWhiteWizard.HP,100)
    assertEquals(MyWhiteWizard.Defense,100)
    assertEquals(MyWhiteWizard.Weight,100)
    assertEquals(MyWhiteWizard.Mana,100)
    assertEquals(MyWhiteWizard.getWeaponSlot, None)
    assertEquals(MyWhiteWizard.getInventory, mutable.LinkedHashSet.empty[Item])
  }
