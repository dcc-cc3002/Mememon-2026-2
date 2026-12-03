package cl.uchile.dcc
package model.factory.potionFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.potions.potionTypes.MagicStrength

/** Concrete factory responsible for creating [[MagicStrength]] potions.
 *
 * @constructor Creates a new MagicStrengthFactory instance.
 */
class MagicStrengthFactory extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new MagicStrength
