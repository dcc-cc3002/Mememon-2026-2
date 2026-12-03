package cl.uchile.dcc
package model.factories

import model.usable.{HealingPotion, Potion}

/** A factory that creates healing potions.
 *
 * Its name can be changed before calling make, so the same factory can create
 * healing potions with different names.
 */
class HealingPotionFactory extends PotionFactory {
  /** The name of the healing potions this factory creates. */
  var name: String = "Healing potion"

  override def make(): Potion = new HealingPotion(name)
}