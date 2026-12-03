package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Wand

/** Concrete factory responsible for creating [[Wand]] weapons.
 *
 * @constructor Creates a factory configured with default attributes for Wand instances.
 */
class WandFactory(attackPoints: Int = 10, weaponWeight: Int = 10, magicAttackPoints: Int = 10) extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Wand(attackPoints, weaponWeight, None, magicAttackPoints)
