package cl.uchile.dcc
package model.items

import model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.exceptions.InvalidInput

abstract class AbstractItem(Name:String) extends Item(Name):
  def receiveDamageFromKnight(source: Knight): Unit = throw new InvalidInput(s"${this.Name} cannot receive Damage")

  def receiveDamageFromThief(source: Thief): Unit = throw new InvalidInput(s"${this.Name} cannot receive Damage")

  def receiveDamageFromArcher(source: Archer): Unit = throw new InvalidInput(s"${this.Name} cannot receive Damage")

  def receiveDamageFromWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${this.Name} cannot receive Damage")

  def receiveDamageFromBW(source: BlackWizard): Unit = throw new InvalidInput(s"${this.Name} cannot receive Damage")

  def receiveDamageFromEnemy(source: Enemy): Unit = throw new InvalidInput(s"${this.Name} cannot receive Damage")

  def equipWeaponToArcher(source: Archer): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")

  def equipWeaponToKnight(source: Knight): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")

  def equipWeaponToThief(source: Thief): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")

  def equipWeaponToWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")

  def equipWeaponToBW(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with ${this.Name}")

  def usePotionOnArcher(source: Archer): Unit = throw new InvalidInput(s"${source.Name} cannot use ${this.Name}")

  def usePotionOnThief(source: Thief): Unit = throw new InvalidInput(s"${source.Name} cannot use ${this.Name}")

  def usePotionOnKnight(source: Knight): Unit = throw new InvalidInput(s"${source.Name} cannot use ${this.Name}")

  def usePotionOnWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot use ${this.Name}")

  def usePotionOnBW(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot use ${this.Name}")

  def receiveHeal(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be healed")

  def receivePurification(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be purified")

  def receiveMeteorite(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot receive Meteorite")

  def receiveThunder(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot receive Thunder")

  def executeMovement(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be moved into ${this.Name}")

  def executeMovement(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be moved into ${this.Name}")

  def executeMovement(source: Archer): Unit = throw new InvalidInput(s"${source.Name} cannot be moved into ${this.Name}")

  def executeMovement(source: Thief): Unit = throw new InvalidInput(s"${source.Name} cannot be moved into ${this.Name}")

  def executeMovement(source: Knight): Unit = throw new InvalidInput(s"${source.Name} cannot be moved into ${this.Name}")

  def executeMovement(source: Enemy): Unit = throw new InvalidInput(s"${source.Name} cannot be moved into ${this.Name}")

  def unequipWeapon(): Unit = throw new InvalidInput(s"${this.Name} doesn't have a weapon")