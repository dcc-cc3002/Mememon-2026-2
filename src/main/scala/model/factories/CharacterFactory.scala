package cl.uchile.dcc
package model.factories

import model.units.Character

/** Contract for the factories that create characters. */
trait CharacterFactory {
  /** Creates a new character, without an equipped weapon, with the current values of the factory. */
  def make(): Character
}