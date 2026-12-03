package cl.uchile.dcc
package model.items.potions

import model.entities.characters.Character
import model.items.AbstractItem

/** Base abstract class for consumable potions.
  *
  * @constructor Creates a new potion with the specified name.
  * @param potionName The display name of the potion.
  */
abstract class AbstractPotion(potionName: String) extends AbstractItem(potionName) with Potion:

  /** Consumes this potion from the character's inventory if present and applies the effect.
    *
    * @param character The character consuming the potion.
    * @param effect The effect function to execute on the character.
    */
  protected def applyAndConsume(character: Character)(effect: => Unit): Unit =
    effect
    character.removeFromInventory(this)
