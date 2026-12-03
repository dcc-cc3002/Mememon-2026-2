package cl.uchile.dcc
package model.factory.PotionFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.potions.potionTypes.RestoreMana

/** Concrete factory responsible for creating [[RestoreMana]] potions.
 *
 * @constructor Creates a new RestoreManaFactory instance.
 */
class RestoreManaFactory extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new RestoreMana
