package cl.uchile.dcc
package model.potions



class HealingPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    val recoveredHealth = (character.maxHealthPoints*0.2).toInt
    character.heal(recoveredHealth)
  }
}