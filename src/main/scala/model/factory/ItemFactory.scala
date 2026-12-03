package cl.uchile.dcc
package model.factory

import model.items.Item

/** Factory contract for instantiating usable [[Item]] instances (weapons and potions). */
trait ItemFactory:

  /** Creates and returns a new [[Item]] instance.
   *
   * @return A newly constructed item.
   */
  def make(): Item
