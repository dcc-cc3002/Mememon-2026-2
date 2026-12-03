package cl.uchile.dcc
package model.factories

import model.units.{Character, Thief}
import model.usable.UsableCommon
/** A factory that creates thieves.
 *
 * Its values can be changed before calling make, so the same factory can create
 * thieves with different characteristics.
 */
class ThiefFactory extends CharacterFactory {
  /** The name of the thieves this factory creates. */
  var name: String = "Thief"
  /** The maximum health points of the thieves this factory creates. */
  var health: Int = 90
  /** The defense points of the thieves this factory creates. */
  var defense: Int = 10
  /** The weight of the thieves this factory creates. */
  var weight: Int = 20
  /** The inventory (weapons and potions) of the thieves this factory creates. */
  var utilities: List[UsableCommon] = Nil

  override def make(): Character = new Thief(name, health, defense, weight, None, utilities)
}