package cl.uchile.dcc
package model.weapons

import cl.uchile.dcc.model.Target
import model.Weapon
import model.units.Character
import cl.uchile.dcc.model.Source

abstract class BaseWeapon(
                         val name: String,
                         val attackPoints: Int,
                         val weight: Int,
                         var owner: Option[Character] = None
                         ) extends Weapon with Target {
  def weaponType: String
  def magitAttackPoints: Int = 0

  override def receiveEquipWeapon(source: Source): Unit = {
    source.equipWeapon(this)
  }
}