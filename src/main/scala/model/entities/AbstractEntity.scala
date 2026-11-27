package cl.uchile.dcc
package model.entities

abstract class AbstractEntity(val Name:String,protected var _HP:Int,protected var _Defense:Int,protected var _Weight:Int) extends Entity:
  def HP : Int = _HP
  def Defense : Int = _Defense
  def Weight : Int = _Weight
