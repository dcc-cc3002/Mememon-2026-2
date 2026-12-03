package cl.uchile.dcc
package model.factories

import model.usable.{ManaPotion, Potion}

/** A factory that creates mana potions.
 *
 * Its name can be changed before calling make, so the same factory can create
 * mana potions with different names.
 */
class ManaPotionFactory extends PotionFactory {
  /** The name of the mana potions this factory creates. */
  var name: String = "Mana potion"

  override def make(): Potion = new ManaPotion(name)
}