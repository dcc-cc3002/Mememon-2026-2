package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.ItemAction
import model.entities.characters.characterTypes.*
import model.interactions.Target

class ConsumePotion extends ItemAction("ConsumePotion"):
  override def executeFromKnight(source: Knight, target: Target): Unit = if Allowed.contains(target) then target.usePotionOnKnight(source)
  override def executeFromThief(source: Thief, target: Target): Unit = if Allowed.contains(target) then target.usePotionOnThief(source)
  override def executeFromArcher(source: Archer, target: Target): Unit = if Allowed.contains(target) then target.usePotionOnArcher(source)
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = if Allowed.contains(target) then target.usePotionOnBW(source)
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = if Allowed.contains(target) then target.usePotionOnWW(source) 
 


