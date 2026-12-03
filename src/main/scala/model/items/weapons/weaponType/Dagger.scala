package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.DefaultCharacter
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.Weapon

class Dagger(ReceivedATKPoints: Int, ReceivedWeight: Int, ReceivedOwner : Option[DefaultCharacter]) extends Weapon("Dagger", ReceivedATKPoints, ReceivedWeight, ReceivedOwner):
  
  override def equipWeaponToArcher(source: Archer): Unit = throw new InvalidWeapon(s"${source.Name} cannot be equipped with ${this.Name}")

  override def equipWeaponToKnight(source: Knight): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = Some(source)
  }

  override def equipWeaponToThief(source: Thief): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = Some(source)
  }

  override def equipWeaponToWW(source: WhiteWizard): Unit = throw new InvalidWeapon(s"${source.Name} cannot be equipped with ${this.Name}")

  override def equipWeaponToBW(source: BlackWizard): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = Some(source)
  }

