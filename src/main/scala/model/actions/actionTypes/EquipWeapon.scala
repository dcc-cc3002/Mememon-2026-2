package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.ItemAction
import model.items.Item

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.interactions.Target

import scala.collection.mutable.ListBuffer

class EquipWeapon extends ItemAction("EquipWeapon"):
  override def executeFromKnight(source: Knight, target: Target): Unit = if Allowed.contains(target) then target.equipWeaponToKnight(source)
  override def executeFromThief(source: Thief, target: Target): Unit = if Allowed.contains(target) then target.equipWeaponToThief(source)
  override def executeFromArcher(source: Archer, target: Target): Unit = if Allowed.contains(target) then target.equipWeaponToArcher(source)
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = if Allowed.contains(target) then target.equipWeaponToBW(source)
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = if Allowed.contains(target) then target.equipWeaponToWW(source) 

