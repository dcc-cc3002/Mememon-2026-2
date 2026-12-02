package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.Potion

import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}

class MagicStrength extends Potion("MagicStrength"):
  override def usePotionOnWW(source: WhiteWizard): Unit = source.EmpoweredSpell=true

  override def usePotionOnBW(source: BlackWizard): Unit = source.EmpoweredSpell=true
