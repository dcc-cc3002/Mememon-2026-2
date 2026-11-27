package cl.uchile.dcc
package model.entities.characters

class MagicCharacter(Name:String, val InitialHP: Int, val InitialDefense:Int, val InitialWeight:Int, val InitialMana:Int) extends DefaultCharacter (Name, InitialHP, InitialDefense, InitialWeight):
  private var CurrentMana:Int = InitialMana
  def Mana : Int = CurrentMana
