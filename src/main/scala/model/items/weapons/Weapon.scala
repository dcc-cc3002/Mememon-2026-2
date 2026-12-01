package cl.uchile.dcc
package model.items.weapons

import model.items.{AbstractItem, Item}

abstract class Weapon(ReceivedName:String, protected val _ATKPoints: Int, protected val _Weight : Int, protected val _Owner : Character) extends AbstractItem(ReceivedName):
  def Damage: Int = _ATKPoints

