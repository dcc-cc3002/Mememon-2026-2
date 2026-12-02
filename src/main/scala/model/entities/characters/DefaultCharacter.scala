package cl.uchile.dcc
package model.entities.characters

import model.entities.AbstractEntity
import model.items.Item
import model.items.weapons.{MagicWeapon, Weapon}

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.exceptions.{InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}

import scala.collection.mutable

abstract class DefaultCharacter(Name:String,InitialHP:Int,InitialDefense:Int,InitialWeight:Int) extends AbstractEntity(Name,InitialHP,InitialDefense,InitialWeight):
  var WeaponSlot: Option[Weapon] = None
  private val Inventory: mutable.Set[Item] = mutable.LinkedHashSet.empty[Item]
  
  def getInventory : mutable.Set[Item] = Inventory

  override def receiveHeal(source: WhiteWizard): Unit = {
    source.WeaponSlot match{
      case Some(w:MagicWeapon) if source.Mana >=15 =>
        val TotalHealing : Int = InitialHP/5 + w.MagicDamage/4
        if source.EmpoweredSpell then {_HP = math.min(InitialHP,_HP + (TotalHealing*1.5).toInt)
        source.EmpoweredSpell=false}
        else _HP = math.min(InitialHP,_HP + TotalHealing)
        source.discountMana(15)
      case Some(w:MagicWeapon) if source.Mana < 15 =>
        throw new NotEnoughMana(s"${source.Mana} is not enough to cast Heal")
      case Some(w) => 
        throw new InvalidWeaponToSpell(s"${this.Name} cannot cast a spell with ${w.Name}")
      case None =>
        throw new WeaponUnequipped(s"${this.Name} isn't able to attack without a weapon")
    }
  }

  override def unequipWeapon(): Unit = WeaponSlot = None

  override def HealedByPotion(): Unit = {
    _HP = math.min(InitialHP,HP+(InitialHP*0.2).toInt)
  }
  
  AvailableActions += "EquipWeapon"
  AvailableActions += "UnequipWeapon"
  AvailableActions += "ConsumePotion"
