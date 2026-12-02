package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.ItemAction
import model.entities.characters.characterTypes.*
import model.interactions.Target

class EquipWeapon extends ItemAction("EquipWeapon"):
  override def executeFromKnight(source: Knight, target: Target): Unit = target.equipWeaponToKnight(source)
  override def executeFromThief(source: Thief, target: Target): Unit =  target.equipWeaponToThief(source)
  override def executeFromArcher(source: Archer, target: Target): Unit = target.equipWeaponToArcher(source)
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.equipWeaponToBW(source)
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.equipWeaponToWW(source)

