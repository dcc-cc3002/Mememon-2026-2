package cl.uchile.dcc
package model.potions

import model.units.Character

/** restores 30% of the max mana points of the character that consumes it
 * @param name is the name of the potion
 *   @constructor creates a mana potion*/

class ManaPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    val recoveredMana = (character.maxManaPoints*0.3).toInt
    character.recoverMana(recoveredMana)
  }
}