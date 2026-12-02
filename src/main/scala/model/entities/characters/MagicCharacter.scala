package cl.uchile.dcc
package model.entities.characters


abstract class MagicCharacter(Name:String, InitialHP: Int, InitialDefense:Int, InitialWeight:Int, InitialMana:Int) extends DefaultCharacter (Name, InitialHP, InitialDefense, InitialWeight):
  private var CurrentMana:Int = InitialMana
  def Mana : Int = CurrentMana
  var EmpoweredSpell : Boolean = false

  def restoreManaByPotion(): Unit =
    CurrentMana= math.min(CurrentMana + (0.3*InitialMana).toInt,InitialMana)
  
  def discountMana(value:Int) : Unit =
    CurrentMana-=value