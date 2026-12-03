package cl.uchile.dcc
package model.factory.PotionFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.potions.potionTypes.Healing

/** Concrete factory responsible for creating [[Healing]] potions.
 *
 * @constructor Creates a new HealingFactory instance.
 */
class HealingFactory extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Healing
