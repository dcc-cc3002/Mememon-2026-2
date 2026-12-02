package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.DefaultCharacter

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

class Thief(InitialHP:Int, InitialDefense:Int, InitialWeight:Int) extends DefaultCharacter("Thief", InitialHP, InitialDefense, InitialWeight):
  override def doAction(action: Action, target: Target): Unit = {
    if HP>0 then action.executeFromThief(this,target)
    else throw new DeadUnitException("Thief is Dead")
  }
