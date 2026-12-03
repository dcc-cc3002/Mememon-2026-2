package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Staff

class StaffFactory extends ItemFactory:
  override def make(factory: ItemFactory): Item = new Staff(10,10,None,10)
