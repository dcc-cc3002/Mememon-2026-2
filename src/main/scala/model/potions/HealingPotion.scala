package cl.uchile.dcc
package model.potions

import model.units.Character

/** restores 20% of the maxHealthPoints of the character that consumes it
 * @param name is the name of the potion
 *  @constructor creates a healing potion*/

class HealingPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    val recoveredHealth = (character.maxHealthPoints*0.2).toInt
    character.heal(recoveredHealth)
  }
}