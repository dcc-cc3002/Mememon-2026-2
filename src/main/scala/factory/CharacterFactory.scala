package cl.uchile.dcc
package factory

import cl.uchile.dcc.characters.Character
import cl.uchile.dcc.characters.commoncharacters.{Archer,Knight,Thief}
import cl.uchile.dcc.characters.magiccharacters.{BlackMage, WhiteMage}

/**
 * defines interface for a character factory
 */

trait CharacterFactory {
  /** creates a new character */
  def makeCharacter(): Character
}

/** define a factory to create a knight */
class KnightFactory(name: String, maxHp: Double, hp: Double, defense: Double, weight: Double) extends CharacterFactory {
  override def makeCharacter(): Character = new Knight(name, maxHp, hp, defense, weight)
}

/** define a factory to create an archer */
class ArcherFactory(name: String, maxHp: Double, hp: Double, defense: Double, weight: Double) extends CharacterFactory {
  override def makeCharacter(): Character = new Archer(name, maxHp, hp, defense, weight)
}

/** define a factory to create thief */
class ThiefFactory(name: String, maxHp: Double, hp: Double, defense: Double, weight: Double) extends CharacterFactory {
  override def makeCharacter(): Character = new Thief(name, maxHp, hp, defense, weight)
}

/** define a factory to create Black Mage*/
class BlackMageFactory(name: String, maxHp: Double, hp: Double, defense: Double, weight: Double, maxMana: Double, mana: Double) extends CharacterFactory {
  override def makeCharacter(): Character = new BlackMage(name, maxHp, hp, defense, weight, maxMana, mana)
}

/** define a factory to create White Mage*/
class WhiteMageFactory(name: String, maxHp: Double, hp: Double, defense: Double, weight: Double, maxMana: Double, mana: Double)  extends CharacterFactory {
  override def makeCharacter(): Character = new WhiteMage(name, maxHp, hp, defense, weight, maxMana, mana)
}


