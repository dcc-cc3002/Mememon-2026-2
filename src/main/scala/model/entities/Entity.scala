package cl.uchile.dcc
package model.entities

trait Entity :
  val Name : String
  protected var _HP : Int
  protected var _Defense: Int
  protected var _Weight : Int
