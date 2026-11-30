package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.MagicAction

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.interactions.Target

class Heal extends MagicAction("Heal"):
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.receiveHeal(source)

