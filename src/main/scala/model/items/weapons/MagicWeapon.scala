package cl.uchile.dcc
package model.items.weapons

class MagicWeapon(ReceivedName:String, ReceivedATKPoints: Int, ReceivedWeight : Int, ReceivedOwner : Character, protected val _MagicATKPoints : Int) 
extends Weapon(ReceivedName, ReceivedATKPoints, ReceivedWeight, ReceivedOwner):
  def MagicDamage : Int = _MagicATKPoints

