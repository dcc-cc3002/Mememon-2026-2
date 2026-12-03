package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Wand

class WandFactory extends ItemFactory:
  override def make(factory: ItemFactory): Item = new Wand(10, 10, None, 10)
