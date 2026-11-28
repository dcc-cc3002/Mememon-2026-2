package cl.uchile.dcc
package model.entities.characters

class MagicCharacter(Name:String, InitialHP: Int, InitialDefense:Int, InitialWeight:Int, InitialMana:Int) extends DefaultCharacter (Name, InitialHP, InitialDefense, InitialWeight):
  private var CurrentMana:Int = InitialMana
  def Mana : Int = CurrentMana
