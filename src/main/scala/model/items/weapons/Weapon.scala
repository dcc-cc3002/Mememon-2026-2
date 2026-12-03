package cl.uchile.dcc
package model.items.weapons

import model.items.{AbstractItem, Item}

import cl.uchile.dcc.model.entities.characters.DefaultCharacter

abstract class Weapon(ReceivedName:String, protected val _ATKPoints: Int, protected val _Weight : Int, protected var _Owner : Option[DefaultCharacter]) extends AbstractItem(ReceivedName):
  def Damage: Int = _ATKPoints

