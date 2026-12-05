package cl.uchile.dcc
package model.weapons

class Sword(name: String,
           attackPoints: Int,
           weight: Int
           ) extends CommonWeapon(name, attackPoints, weight){
  override def weaponType: String = "sword"
}