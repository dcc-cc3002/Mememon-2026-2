package cl.uchile.dcc
package model.actions

import model.usable.Weapon

/** Action to equip a weapon. The weapon to equip is the target of the action.
 *
 * @param name The name of the action.
 * @param objects The weapons the action can use.
 */
class EquipWeapon(val name: String, val objects: List[Weapon]) extends ActionWithUsable {
  override def execute(source: Source, target: Target): Boolean =
    source.equipWeaponTo(target)
}