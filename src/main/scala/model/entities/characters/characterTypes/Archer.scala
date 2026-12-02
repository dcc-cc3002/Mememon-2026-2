package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.DefaultCharacter

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

class Archer(InitialHP:Int, InitialDefense:Int, InitialWeight:Int) extends DefaultCharacter("Archer", InitialHP, InitialDefense, InitialWeight):
  override def doAction(action:Action,target:Target): Unit = {
    if HP>0 then action.executeFromArcher(this,target)
    else throw new DeadUnitException("Archer is Dead")
  }
