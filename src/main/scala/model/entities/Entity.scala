package cl.uchile.dcc
package model.entities

import model.interactions.{Source, Target}

import cl.uchile.dcc.model.map.Panel

trait Entity extends Source with Target:
  val Name : String
  protected var _HP : Int
  protected var _Defense: Int
  protected var _Weight : Int
  var CurrentPosition : Option[Panel]

  def HP: Int
  def Defense: Int
  def Weight: Int
  def ShowActionBar: Int
  
  def AddBar(value:Int): Unit
  def ResetBar() : Unit
