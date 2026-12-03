package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Staff

/** Concrete factory responsible for creating [[Staff]] weapons.
 *
 * @constructor Creates a factory configured with default attributes for Staff instances.
 */
class StaffFactory(attackPoints: Int = 10, weaponWeight: Int = 10, magicAttackPoints: Int = 10) extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Staff(attackPoints, weaponWeight, None, magicAttackPoints)
