package cl.uchile.dcc
package model.factories

/** Contract for the factories that create characters that can use magic. */
trait MagicCharacterFactory extends CharacterFactory {
  /** The maximum mana points of the characters this factory creates. */
  var mana: Int
}