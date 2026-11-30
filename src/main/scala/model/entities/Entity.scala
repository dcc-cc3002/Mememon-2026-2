package cl.uchile.dcc
package model.entities

import model.interactions.{Source, Target}

trait Entity extends Source with Target:
  val Name : String
  protected var _HP : Int
  protected var _Defense: Int
  protected var _Weight : Int

  def HP: Int
  def Defense: Int
  def Weight: Int
  def ShowActionBar: Int
  
  def AddBar(value:Int): Unit
  def ResetBar() : Unit
