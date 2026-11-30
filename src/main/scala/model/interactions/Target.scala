package cl.uchile.dcc
package model.interactions

import model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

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
