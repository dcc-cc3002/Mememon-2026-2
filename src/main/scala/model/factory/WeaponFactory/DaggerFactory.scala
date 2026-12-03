package cl.uchile.dcc
package model.factory.WeaponFactory

import model.factory.ItemFactory

import cl.uchile.dcc.model.items.Item
import cl.uchile.dcc.model.items.weapons.weaponType.Dagger

class DaggerFactory extends ItemFactory:
  override def make(): Item = new Dagger(10,10,None)
