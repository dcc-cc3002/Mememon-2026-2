package cl.uchile.dcc
package model.factories

import model.units.{Character, WhiteWizard}
import model.usable.UsableCommon

/** A factory that creates white wizards.
 *
 * Its values can be changed before calling make, so the same factory can create
 * white wizards with different characteristics.
 */
class WhiteWizardFactory extends MagicCharacterFactory {
  /** The name of the white wizards this factory creates. */
  var name: String = "White wizard"
  /** The maximum health points of the white wizards this factory creates. */
  var health: Int = 85
  /** The defense points of the white wizards this factory creates. */
  var defense: Int = 8
  /** The weight of the white wizards this factory creates. */
  var weight: Int = 30
  /** The inventory (weapons and potions) of the white wizards this factory creates. */
  var utilities: List[UsableCommon] = Nil
  /** The maximum mana points of the white wizards this factory creates. */
  var mana: Int = 100

  override def make(): Character = new WhiteWizard(name, health, defense, weight, None, utilities, mana)
}