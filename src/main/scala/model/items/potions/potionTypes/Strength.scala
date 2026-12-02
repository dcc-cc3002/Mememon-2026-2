package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.Potion

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

class Strength(ReceivedName:String) extends Potion(ReceivedName):
  override def usePotionOnArcher(source: Archer): Unit = source.increaseDefense()

  override def usePotionOnThief(source: Thief): Unit = source.increaseDefense()

  override def usePotionOnKnight(source: Knight): Unit = source.increaseDefense()

  override def usePotionOnWW(source: WhiteWizard): Unit = source.increaseDefense()

  override def usePotionOnBW(source: BlackWizard): Unit = source.increaseDefense()
