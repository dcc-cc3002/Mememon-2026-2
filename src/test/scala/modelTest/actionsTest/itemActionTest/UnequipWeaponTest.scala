package cl.uchile.dcc
package modelTest.actionsTest.itemActionTest

import model.actions.actionTypes.{EquipWeapon, UnequipWeapon}

import munit.FunSuite

class UnequipWeaponTest extends FunSuite:
  test("UnequipWeapon innit works"){
    val MyUnequipWeapon : UnequipWeapon = new UnequipWeapon
    assertEquals(MyUnequipWeapon.Name,"UnequipWeapon")
  }
