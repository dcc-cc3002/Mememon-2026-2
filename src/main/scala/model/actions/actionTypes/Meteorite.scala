package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.MagicAction
import model.entities.characters.characterTypes.BlackWizard
import model.interactions.Target

class Meteorite extends MagicAction("Meteorite"):
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.receiveMeteorite(source)

