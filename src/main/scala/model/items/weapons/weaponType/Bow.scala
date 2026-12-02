package cl.uchile.dcc
package model.items.weapons.weaponType

import model.items.weapons.Weapon

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.exceptions.InvalidInput

class Bow(ReceivedName:String,ReceivedATKPoints: Int, ReceivedWeight: Int, ReceivedOwner : Character) extends Weapon(ReceivedName, ReceivedATKPoints, ReceivedWeight, ReceivedOwner):

  override def equipWeaponToArcher(source: Archer): Unit = ???
  
  override def equipWeaponToKnight(source: Knight): Unit = ???
  
  override def equipWeaponToThief(source: Thief): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")
  
  override def equipWeaponToWW(source: WhiteWizard): Unit = ???
  
  override def equipWeaponToBW(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")
