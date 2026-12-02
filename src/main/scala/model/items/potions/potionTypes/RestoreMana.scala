package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.Potion

import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}

class RestoreMana(ReceivedName:String) extends Potion(ReceivedName):
  override def usePotionOnWW(source: WhiteWizard): Unit = source.restoreManaByPotion()

  override def usePotionOnBW(source: BlackWizard): Unit = source.restoreManaByPotion()

