package cl.uchile.dcc
package model.interactions

import model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

import cl.uchile.dcc.model.entities.characters.DefaultCharacter
import cl.uchile.dcc.model.entities.enemy.Enemy

trait Target:
  def receiveDamageFromKnight(source:Knight): Unit
  def receiveDamageFromThief(source:Thief): Unit
  def receiveDamageFromArcher(source:Archer): Unit
  def receiveDamageFromWW(source:WhiteWizard): Unit
  def receiveDamageFromBW(source:BlackWizard): Unit
  def receiveDamageFromEnemy(source:Enemy): Unit
  
  def equipWeaponToArcher(source:Archer): Unit
  def equipWeaponToKnight(source:Knight): Unit
  def equipWeaponToThief(source:Thief): Unit
  def equipWeaponToWW(source:WhiteWizard): Unit
  def equipWeaponToBW(source:BlackWizard): Unit
  
  def usePotionOnArcher(source:Archer): Unit
  def usePotionOnThief(source:Thief): Unit
  def usePotionOnKnight(source:Knight): Unit
  def usePotionOnWW(source:WhiteWizard): Unit
  def usePotionOnBW(source:BlackWizard): Unit
  
  def receiveHeal(source:WhiteWizard): Unit
  def receivePurification(source:WhiteWizard): Unit
  def receiveMeteorite(source:BlackWizard): Unit
  def receiveThunder(source:BlackWizard): Unit
  
  def executeMovement(source:BlackWizard): Unit
  def executeMovement(source:WhiteWizard): Unit
  def executeMovement(source:Archer): Unit
  def executeMovement(source:Thief): Unit
  def executeMovement(source:Knight): Unit
  def executeMovement(source:Enemy): Unit
  
  def unequipWeapon(): Unit