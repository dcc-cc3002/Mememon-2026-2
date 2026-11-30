package cl.uchile.dcc
package model.entities

import model.actions.Action
import model.interactions.Target

abstract class AbstractEntity(val Name:String,protected var _HP:Int,protected var _Defense:Int,protected var _Weight:Int) extends Entity:
  def HP : Int = _HP
  def Defense : Int = _Defense
  def Weight : Int = _Weight

  private var ActionBar : Int = 0
  def ShowActionBar : Int = ActionBar
  def AddBar(value:Int): Unit = if value>0 then ActionBar += value
  def ResetBar() : Unit = ActionBar = 0
