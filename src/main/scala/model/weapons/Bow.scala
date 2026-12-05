package cl.uchile.dcc
package model.weapons

class Bow(name: String,
          attackPoints: Int,
          weight: Int
         ) extends CommonWeapon(name, attackPoints, weight){
  override def weaponType: String = "bow"
}