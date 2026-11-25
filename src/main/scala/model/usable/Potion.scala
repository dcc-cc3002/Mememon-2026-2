package cl.uchile.dcc
package model.usable

import model.actions.DefaultTarget
import model.units.Character

/** Contract for potions that characters can consume.
 *
 * A potion is the target of the ConsumePotion action, and it can only receive that action;
 * every other action fails.
 */
trait Potion extends usableCommon with DefaultTarget {
  /** Applies the effect of the potion on a character.
   *
   * @param character The character that consumes the potion.
   * @return True if the potion has an effect on the character, false otherwise.
   */
  def applyTo(character: Character): Boolean

  // Target, a character consumes this potion
  override def receivesConsumePotion(character: Character): Boolean =
    character.consume(this)
}