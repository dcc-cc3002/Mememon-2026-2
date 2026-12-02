package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.DefaultCharacter
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.Weapon

class Dagger(ReceivedName:String, ReceivedATKPoints: Int, ReceivedWeight: Int, ReceivedOwner : DefaultCharacter) extends Weapon(ReceivedName, ReceivedATKPoints, ReceivedWeight, ReceivedOwner):
  
  override def equipWeaponToArcher(source: Archer): Unit = throw new InvalidWeapon(s"${source.Name} cannot be equipped with ${this.Name}")

  override def equipWeaponToKnight(source: Knight): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = source
  }

  override def equipWeaponToThief(source: Thief): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = source
  }

  override def equipWeaponToWW(source: WhiteWizard): Unit = throw new InvalidWeapon(s"${source.Name} cannot be equipped with ${this.Name}")

  override def equipWeaponToBW(source: BlackWizard): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = source
  }

