package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractItemAction, ItemAction}
import model.entities.characters.characterTypes.*
import model.interactions.Target

/** Item action allowing a playable character to equip a compatible [[model.items.weapons.Weapon]].
 *
 * @constructor Creates a new EquipWeapon action instance.
 */
class EquipWeapon extends AbstractItemAction("EquipWeapon"):

  /** @inheritdoc  */
  override def executeFromKnight(source: Knight, target: Target): Unit = target.equipWeaponToKnight(source)

  /** @inheritdoc  */
  override def executeFromThief(source: Thief, target: Target): Unit =  target.equipWeaponToThief(source)

  /** @inheritdoc  */
  override def executeFromArcher(source: Archer, target: Target): Unit = target.equipWeaponToArcher(source)

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.equipWeaponToBlackWizard(source)

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.equipWeaponToWhiteWizard(source)

