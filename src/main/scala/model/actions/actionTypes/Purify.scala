package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.MagicAction

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.interactions.Target

class Purify extends MagicAction("Purify"):
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.receivePurification(source)

