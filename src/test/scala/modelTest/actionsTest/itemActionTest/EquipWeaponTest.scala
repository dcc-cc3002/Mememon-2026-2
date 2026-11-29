package cl.uchile.dcc
package modelTest.actionsTest.itemActionTest

import model.actions.actionTypes.EquipWeapon

import munit.FunSuite

class EquipWeaponTest extends FunSuite:
  test("EquipWeapon innit works"){
    val MyEquipWeapon : EquipWeapon = new EquipWeapon
    assertEquals(MyEquipWeapon.Name,"EquipWeapon")
  }
