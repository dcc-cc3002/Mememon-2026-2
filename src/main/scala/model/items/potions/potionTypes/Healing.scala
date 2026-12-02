package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.Potion

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.exceptions.InvalidInput

class Healing(ReceivedName:String) extends Potion(ReceivedName):
  override def usePotionOnArcher(source: Archer): Unit = source.HealedByPotion()

  override def usePotionOnThief(source: Thief): Unit = source.HealedByPotion()

  override def usePotionOnKnight(source: Knight): Unit = source.HealedByPotion()

  override def usePotionOnWW(source: WhiteWizard): Unit = source.HealedByPotion()

  override def usePotionOnBW(source: BlackWizard): Unit = source.HealedByPotion()
