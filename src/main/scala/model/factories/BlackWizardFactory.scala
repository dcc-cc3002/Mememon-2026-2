package cl.uchile.dcc
package model.factories

import model.units.{Character, BlackWizard}
import model.usable.UsableCommon

/** A factory that creates black wizards.
 *
 * Its values can be changed before calling make, so the same factory can create
 * black wizards with different characteristics.
 */
class BlackWizardFactory extends MagicCharacterFactory {
  /** The name of the black wizards this factory creates. */
  var name: String = "Black wizard"
  /** The maximum health points of the black wizards this factory creates. */
  var health: Int = 80
  /** The defense points of the black wizards this factory creates. */
  var defense: Int = 8
  /** The weight of the black wizards this factory creates. */
  var weight: Int = 30
  /** The inventory (weapons and potions) of the black wizards this factory creates. */
  var utilities: List[UsableCommon] = Nil
  /** The maximum mana points of the black wizards this factory creates. */
  var mana: Int = 100

  override def make(): Character = new BlackWizard(name, health, defense, weight, None, utilities, mana)
}