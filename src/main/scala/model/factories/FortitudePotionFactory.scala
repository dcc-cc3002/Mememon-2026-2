package cl.uchile.dcc
package model.factories

import model.usable.{FortitudePotion, Potion}

/** A factory that creates fortitude potions.
 *
 * Its name can be changed before calling make, so the same factory can create
 * fortitude potions with different names.
 */
class FortitudePotionFactory extends PotionFactory {
  /** The name of the fortitude potions this factory creates. */
  var name: String = "Fortitude potion"

  override def make(): Potion = new FortitudePotion(name)
}