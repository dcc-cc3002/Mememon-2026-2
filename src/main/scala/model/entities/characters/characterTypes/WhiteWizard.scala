package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.MagicCharacter

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

class WhiteWizard(InitialHP:Int, InitialDefense:Int, InitialWeight:Int, InitialMana:Int) extends MagicCharacter("WhiteWizard", InitialHP, InitialDefense, InitialWeight, InitialMana):
  override def doAction(action: Action, target: Target): Unit = {
    if HP>0 then action.executeFromWhiteWizard(this,target)
    else throw new DeadUnitException("WhiteWizard is Dead")
    AvailableActions+="Purify"
    AvailableActions+="Heal"
  }
