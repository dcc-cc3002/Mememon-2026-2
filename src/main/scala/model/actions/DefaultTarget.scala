package cl.uchile.dcc
package model.actions

import model.exceptions.InvalidActionException
import model.units.{Character, UnitsCommon}

/** Base for the targets that cannot receive most actions, like weapons and potions.
 *
 * Every action fails by default: Heal and Purify throw an InvalidActionException,
 * because of their restrictions, and the other actions return false.
 * Each target overrides only the actions it can receive.
 */
trait DefaultTarget extends Target {
  override def receivesAttack(source: Source): Boolean = false
  override def receivesMove(unit: UnitsCommon): Boolean = false
  override def receivesEquipWeapon(character: Character): Boolean = false
  override def receivesConsumePotion(character: Character): Boolean = false
  override def receivesThunder(source: Source): Boolean = false
  override def receivesMeteor(source: Source): Boolean = false

  override def receivesHeal(source: Source): Boolean = {
    throw new InvalidActionException("Heal cannot be applied to this target. Only characters can be healed.")
  }

  override def receivesPurify(source: Source): Boolean = {
    throw new InvalidActionException("Purify cannot be applied to this target. Only enemies can be purified.")
  }
}