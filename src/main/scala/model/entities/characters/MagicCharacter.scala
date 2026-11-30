package cl.uchile.dcc
package model.entities.characters

import model.items.weapons.MagicWeapon

abstract class MagicCharacter(Name:String, InitialHP: Int, InitialDefense:Int, InitialWeight:Int, InitialMana:Int) extends DefaultCharacter (Name, InitialHP, InitialDefense, InitialWeight):
  private var CurrentMana:Int = InitialMana
  def Mana : Int = CurrentMana

  protected var MagicWeaponSlot: Option[MagicWeapon] = None
  
  def MagicDamage : Int = {
    if MagicWeaponSlot.isDefined then MagicWeaponSlot.get.ShowMagicPts
    else 0
  }