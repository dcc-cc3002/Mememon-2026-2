package cl.uchile.dcc
package model.factories

import model.usable.UsableCommon
import model.units.{Character, Knight}

/** A factory that creates knights.
 *
 * Its values can be changed before calling make, so the same factory can create
 * knights with different characteristics.
 */
class KnightFactory extends CharacterFactory {
  /** The name of the knights this factory creates. */
  var name: String = "Knight"
  /** The maximum health points of the knights this factory creates. */
  var health: Int = 120
  /** The defense points of the knights this factory creates. */
  var defense: Int = 20
  /** The weight of the knights this factory creates. */
  var weight: Int = 40
  /** The inventory (weapons and potions) of the knights this factory creates. */
  var utilities: List[UsableCommon] = Nil

  override def make(): Character = new Knight(name, health, defense, weight, None, utilities)
}