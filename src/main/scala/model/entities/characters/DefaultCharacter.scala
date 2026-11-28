package cl.uchile.dcc
package model.entities.characters

import model.entities.AbstractEntity
import model.items.Item
import model.items.weapons.Weapon

import scala.collection.mutable

abstract class DefaultCharacter(Name:String,InitialHP:Int,InitialDefense:Int,InitialWeight:Int) extends AbstractEntity(Name,InitialHP,InitialDefense,InitialWeight):
  private var WeaponSlot: Option[Weapon] = None
  private var Inventory: mutable.Set[Item] = mutable.LinkedHashSet.empty[Item]
  
  def getWeaponSlot : Option[Weapon] = WeaponSlot
  def getInventory : mutable.Set[Item] = Inventory
