package cl.uchile.dcc
package model.units

class Archer(name: String,
             healthPoints: Int,
             defensePoints: Int,
             weight: Int
            ) extends CommonCharacter(name, healthPoints, defensePoints, weight){
  override def allowedWeapons: Set[String] = {
    Set("sword", "bow", "wand")
  }
}