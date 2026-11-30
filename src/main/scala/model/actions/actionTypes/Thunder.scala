package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.MagicAction
import model.entities.characters.characterTypes.BlackWizard
import model.interactions.Target

class Thunder extends MagicAction("Thunder"):
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.receiveThunder(source)


