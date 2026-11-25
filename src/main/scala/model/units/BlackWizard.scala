package cl.uchile.dcc
package model.units

import model.actions.{ActionContract, Meteor, Thunder, Target}
import model.usable.{Weapon, UsableCommon}

/** A black wizard, a magic character that can cast Thunder and Meteor.
 *
 * It can equip: daggers, wands, staves.
 *
 * @param name The name of the unit.
 * @param health The maximum health points of the unit.
 * @param defense The defense points the unit starts with.
 * @param weight The weight of the unit.
 * @param weapon The weapon the character starts with, if any.
 * @param utilities The inventory of usable items the character starts with.
 * @param mana The maximum mana points of the character.
 */
class BlackWizard(name: String, health: Int, defense: Int, weight:
Int, weapon: Option[Weapon], utilities: List[UsableCommon], mana: Int) extends AbstractMagicCharacter(name, health, defense, weight, weapon, utilities, mana) {
  private val thunderCost: Int = 20
  private val meteorCost: Int = 50

  override def thunderTo(target: Target): Boolean = {
    checkMagicWeapon("Thunder")
    checkEnoughMana(thunderCost, "Thunder")
    if (target.receivesThunder(this)) {
      spendMana(thunderCost)
      true
    }
    else {
      false
    }
  }

  override def meteorTo(target: Target): Boolean = {
    checkMagicWeapon("Meteor")
    checkEnoughMana(meteorCost, "Meteor")
    if (target.receivesMeteor(this)) {
      spendMana(meteorCost)
      true
    }
    else {
      false
    }
  }

  override def canEquipDagger: Boolean = true
  override def canEquipWand: Boolean = true
  override def canEquipStaff: Boolean = true

  override def actions: List[ActionContract] =
    super.actions ++ List(new Thunder("Thunder"), new Meteor("Meteor"))
}