package cl.uchile.dcc
package model.items.weapons

import model.entities.characters.DefaultCharacter

class MagicWeapon(ReceivedName:String, ReceivedATKPoints: Int, ReceivedWeight : Int, ReceivedOwner : Option[DefaultCharacter], protected val _MagicATKPoints : Int) 
extends Weapon(ReceivedName, ReceivedATKPoints, ReceivedWeight, ReceivedOwner):
  def MagicDamage : Int = _MagicATKPoints

