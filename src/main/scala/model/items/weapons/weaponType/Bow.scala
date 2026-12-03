package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.DefaultCharacter
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.Weapon

class Bow(ReceivedATKPoints: Int, ReceivedWeight: Int, ReceivedOwner : Option[DefaultCharacter]) extends Weapon("Bow", ReceivedATKPoints, ReceivedWeight, ReceivedOwner):

  override def equipWeaponToArcher(source: Archer): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = Some(source)
  }

  override def equipWeaponToKnight(source: Knight): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = Some(source)
  }

  override def equipWeaponToThief(source: Thief): Unit = throw new InvalidWeapon(s"${source.Name} cannot be equipped with ${this.Name}")

  override def equipWeaponToWW(source: WhiteWizard): Unit = {
    source.WeaponSlot = Some(this)
    this._Owner = Some(source)
  }

  override def equipWeaponToBW(source: BlackWizard): Unit = throw new InvalidWeapon(s"${source.Name} cannot be equipped with ${this.Name}")
