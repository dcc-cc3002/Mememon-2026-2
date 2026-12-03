package cl.uchile.dcc
package model.factory.PotionFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.potions.potionTypes.Strength

/** Concrete factory responsible for creating [[Strength]] potions.
 *
 * @constructor Creates a new StrengthFactory instance.
 */
class StrengthFactory extends ItemFactory:

  /** @inheritdoc */
  override def make(): Item = new Strength
