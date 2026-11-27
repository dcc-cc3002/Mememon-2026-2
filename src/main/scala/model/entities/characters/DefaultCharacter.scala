package cl.uchile.dcc
package model.entities.characters

import model.entities.AbstractEntity

import scala.collection.mutable

abstract class DefaultCharacter(Name:String,InitialHP:Int,InitialDefense:Int,InitialWeight:Int) extends AbstractEntity(Name,InitialHP,InitialDefense,InitialWeight):
  protected var WeaponSlot: Option[Weapon] = None
  protected var Inventory: mutable.Set[Item] = mutable.LinkedHashSet.empty[Item]

