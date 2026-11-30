package cl.uchile.dcc
package model.entities

import model.actions.Action
import model.interactions.Target

import cl.uchile.dcc.model.map.Panel

abstract class AbstractEntity(val Name:String,protected var _HP:Int,protected var _Defense:Int,protected var _Weight:Int) extends Entity:
  def HP : Int = _HP
  def Defense : Int = _Defense
  def Weight : Int = _Weight

  private var ActionBar : Int = 0
  def ShowActionBar : Int = ActionBar
  def AddBar(value:Int): Unit = if value>0 then ActionBar += value
  def ResetBar() : Unit = ActionBar = 0

  var CurrentPosition : Panel = new Panel(0,0) //default, has to change when an entity enters into a MapPanel 
