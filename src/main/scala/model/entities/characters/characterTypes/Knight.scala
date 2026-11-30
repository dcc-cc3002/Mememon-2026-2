package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.DefaultCharacter

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.interactions.Target

class Knight(InitialHP:Int, InitialDefense:Int, InitialWeight:Int) extends DefaultCharacter("Knight", InitialHP, InitialDefense, InitialWeight):
  override def doAction(action: Action, target: Target): Unit = action.executeFromKnight(this, target)
