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
  require(attackPoints >= 0)
  require(weight >= 0)
  
  def weaponType: String
  def magicAttackPoints: Int = 0

  override def receiveEquipWeapon(source: Source): Unit = {
    source.equipWeapon(this)
  }
}