package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Dagger

/** Concrete factory responsible for creating [[Dagger]] weapons.
 *
 * @constructor Creates a factory configured with default attributes for Dagger instances.
 */
class DaggerFactory(attackPoints: Int = 10, weaponWeight: Int = 10) extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Dagger(attackPoints, weaponWeight, None)
