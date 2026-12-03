package cl.uchile.dcc
package model.factory.PotionFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.potions.potionTypes.RestoreMana

class RestoreManaFactory extends ItemFactory:
  override def make(factory: ItemFactory): Item = new RestoreMana
