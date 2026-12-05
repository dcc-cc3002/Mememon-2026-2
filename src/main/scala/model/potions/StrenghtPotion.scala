package cl.uchile.dcc
package model.potions

class StrenghtPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    character.increaseDefenseBonus(0.15)
  }
}