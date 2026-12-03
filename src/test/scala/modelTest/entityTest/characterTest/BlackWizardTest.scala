package cl.uchile.dcc
package modelTest.entityTest.characterTest

import model.entities.characters.characterTypes.BlackWizard
import model.items.Item

import munit.FunSuite

import scala.collection.mutable

class BlackWizardTest extends FunSuite:
  test("BlackWizard innit works"){
    val MyBlackWizard : BlackWizard = new BlackWizard(100,100,100,100)
    assertEquals(MyBlackWizard.name,"BlackWizard")
    assertEquals(MyBlackWizard.hp,100)
    assertEquals(MyBlackWizard.defense,100)
    assertEquals(MyBlackWizard.weight,100)
    assertEquals(MyBlackWizard.mana,100)
    assertEquals(MyBlackWizard.weaponSlot, None)
    assert(MyBlackWizard.inventory.isEmpty)
  }
