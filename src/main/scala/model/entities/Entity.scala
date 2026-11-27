package cl.uchile.dcc
package model.entities

trait Entity :
  val Name : String
  protected var HP : Int
  protected var Defense: Int
  protected var Weight : Int
