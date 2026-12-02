package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.ItemAction

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.interactions.Target

class UnequipWeapon extends ItemAction("UnequipWeapon"){
  override def executeFromKnight(source: Knight, target: Target): Unit = target.unequipWeapon()
  override def executeFromThief(source: Thief, target: Target): Unit = target.unequipWeapon()
  override def executeFromArcher(source: Archer, target: Target): Unit = target.unequipWeapon()
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.unequipWeapon()
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.unequipWeapon()
}
