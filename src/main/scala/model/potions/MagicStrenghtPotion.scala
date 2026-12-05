package cl.uchile.dcc
package model.potions

class MagicStrenghtPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    
    character.increaseMagicStrenghtBonus(0.5)
  }
}
