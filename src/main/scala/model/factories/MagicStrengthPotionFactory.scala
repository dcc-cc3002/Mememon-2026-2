package cl.uchile.dcc
package model.factories

import model.usable.{MagicStrengthPotion, Potion}

/** A factory that creates magic strength potions.
 *
 * Its name can be changed before calling make, so the same factory can create
 * magic strength potions with different names.
 */
class MagicStrengthPotionFactory extends PotionFactory {
  /** The name of the magic strength potions this factory creates. */
  var name: String = "Magic strength potion"

  override def make(): Potion = new MagicStrengthPotion(name)
}