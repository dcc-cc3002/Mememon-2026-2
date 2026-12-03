package cl.uchile.dcc
package modelTest.entityTest.characterTest

import model.entities.characters.characterTypes.WhiteWizard

import cl.uchile.dcc.model.items.Item
import munit.FunSuite

import scala.collection.mutable

class WhiteWizardTest extends FunSuite:
  test("WhiteWizard innit works"){
    val MyWhiteWizard : WhiteWizard = new WhiteWizard(100,100,100,100)
    assertEquals(MyWhiteWizard.name,"WhiteWizard")
    assertEquals(MyWhiteWizard.hp,100)
    assertEquals(MyWhiteWizard.defense,100)
    assertEquals(MyWhiteWizard.weight,100)
    assertEquals(MyWhiteWizard.mana,100)
    assertEquals(MyWhiteWizard.weaponSlot, None)
    assert(MyWhiteWizard.inventory.isEmpty)
  }
