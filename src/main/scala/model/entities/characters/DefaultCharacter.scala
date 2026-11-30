package cl.uchile.dcc
package model.entities.characters

import model.entities.AbstractEntity
import model.items.Item
import model.items.weapons.Weapon

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.exceptions.InvalidWeaponToSpell

import scala.collection.mutable

abstract class DefaultCharacter(Name:String,InitialHP:Int,InitialDefense:Int,InitialWeight:Int) extends AbstractEntity(Name,InitialHP,InitialDefense,InitialWeight):
  protected var WeaponSlot: Option[Weapon] = None
  private var Inventory: mutable.Set[Item] = mutable.LinkedHashSet.empty[Item]

  override def Damage: Int = {
    if WeaponSlot.isDefined then WeaponSlot.get.ShowAttackPts
    else 0
  }
  
  def getWeaponSlot : Option[Weapon] = WeaponSlot
  def getInventory : mutable.Set[Item] = Inventory

  override def receiveHeal(source: WhiteWizard): Unit = {
    val TotalHeal : Int = (InitialHP*0.2 + source.MagicDamage/4).toInt
    if source.MagicDamage == 0 then throw InvalidWeaponToSpell(s"${this.Name} doesn't have the right weapon to cast Heal")
  }
