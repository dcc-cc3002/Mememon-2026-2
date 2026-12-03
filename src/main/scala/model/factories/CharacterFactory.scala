package cl.uchile.dcc
package model.factories

import model.units.Character
import model.usable.UsableCommon

/** Contract for the factories that create characters.
 *
 * Its values can be changed before calling make, so the client can choose the
 * resources of the next characters without knowing the concrete factory.
 */
trait CharacterFactory {
  /** Creates a new character, without an equipped weapon, with the current values of the factory. */
  def make(): Character
  /** The maximum health points of the characters this factory creates. */
  var health: Int
  /** The defense points of the characters this factory creates. */
  var defense: Int
  /** The inventory (weapons and potions) of the characters this factory creates. */
  var utilities: List[UsableCommon]
}