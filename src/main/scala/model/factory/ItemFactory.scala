package cl.uchile.dcc
package model.factory

import model.items.Item

trait ItemFactory:
  def make(factory: ItemFactory): Item 
