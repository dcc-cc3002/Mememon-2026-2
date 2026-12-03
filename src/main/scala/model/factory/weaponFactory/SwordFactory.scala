package cl.uchile.dcc
package model.factory.weaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Sword

/** Concrete factory responsible for creating [[Sword]] weapons.
 *
 * @constructor Creates a factory configured with default attributes for Sword instances.
 */
class SwordFactory(attackPoints: Int = 10, weaponWeight: Int = 10) extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Sword(attackPoints, weaponWeight, None)
