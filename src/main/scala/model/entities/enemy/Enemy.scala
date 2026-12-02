package cl.uchile.dcc
package model.entities.enemy

import model.entities.AbstractEntity

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.exceptions.{DeadUnitException, InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}
import cl.uchile.dcc.model.interactions.Target
import cl.uchile.dcc.model.items.weapons.MagicWeapon

class Enemy(protected var _Attack:Int, InitialHP:Int, InitialDefense:Int, InitialWeight:Int ) extends AbstractEntity("Enemy",InitialHP,InitialDefense,InitialWeight):
  def AttackPoints : Int = _Attack
  
  def Damage: Int = AttackPoints

  override def doAction(action: Action, target: Target): Unit =
    if HP>0 then action.executeFromEnemy(this,target)
    else throw new DeadUnitException(s"${this.Name} is Dead")


  override def receivePurification(source: WhiteWizard): Unit = {
    source.WeaponSlot match {
      case Some(subClass: MagicWeapon) if source.Mana>=25=>
        val TotalDamage: Int = (HP*15) / 100 + subClass.MagicDamage / 2
        if source.EmpoweredSpell then {_HP = math.max(0, _HP - (TotalDamage*1.5).toInt)
        source.EmpoweredSpell=false}
        else _HP = math.max(0, _HP - TotalDamage)
        source.discountMana(25)
      case Some(subClass: MagicWeapon) if source.Mana < 25 =>
        throw new NotEnoughMana(s"${source.Mana} is not enough to cast Purify")
      case Some(e) =>
        throw new InvalidWeaponToSpell(s"${this.Name} cannot cast a spell with ${e.Name}")
      case None =>
        throw new WeaponUnequipped(s"${this.Name} isn't able to attack without a weapon")
    }

  }
