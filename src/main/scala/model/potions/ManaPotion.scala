package cl.uchile.dcc
package model.potions

class ManaPotion(name: String) extends BasePotion(name) {
  override def applyEffect(character: Character): Unit = {
    val recoveredMana = (character.maxManaPoints*0.3).toInt
    character.recoverMana(recoveredMana)
  }
}