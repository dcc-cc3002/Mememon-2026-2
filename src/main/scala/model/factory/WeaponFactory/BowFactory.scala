package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Bow


/** Concrete factory responsible for creating [[Bow]] weapons.
 *
 * @constructor Creates a factory configured with default attributes for Bow instances.
 */
class BowFactory(attackPoints: Int = 10, weaponWeight: Int = 10) extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Bow(attackPoints, weaponWeight, None)
