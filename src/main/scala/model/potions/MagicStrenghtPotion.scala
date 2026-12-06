package cl.uchile.dcc
package model.potions

import model.units.Character

/** raises the damage of the next spell of the character that consumes it by a 50%  
 * @param name is the name of the potion
 * @constructor creates a magicStrenght potion*/

class MagicStrenghtPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    
    character.increaseMagicStrenghtBonus(0.5)
  }
}
