package cl.uchile.dcc
package model.weapons

abstract class MagicWeapon(name: String,
                          attackPoints: Int,
                          weight: Int,
                          override val magicAttackPoints: Int
                          ) extends BaseWeapon(name,attackPoints,weight){
  require(magicAttackPoints >= 0)
}