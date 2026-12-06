package cl.uchile.dcc
package model.actions

import model.{Source, Target}

/** makes a character able to equip a weapon
 * @constructor creates an equipWeapon action */

class EquipWeapon extends Action {
  override def id: String = "equipWeapon"
  override def doAction(source: Source, target: Target): Unit = {
    target.receiveEquipWeapon(source)
  }
}