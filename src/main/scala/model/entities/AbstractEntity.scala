package cl.uchile.dcc
package model.entities

import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.*
import model.items.weapons.MagicWeapon
import model.map.Panel

import scala.collection.mutable.ListBuffer

abstract class AbstractEntity(val Name:String,protected var _HP:Int,protected var _Defense:Int,protected var _Weight:Int) extends Entity:
  def HP : Int = _HP
  def Defense : Int = _Defense
  def Weight : Int = _Weight
  private val HPMax : Int = _HP

  private var ActionBar : Int = 0
  def ShowActionBar : Int = ActionBar
  def AddBar(value:Int): Unit = if value>0 then ActionBar += value
  def ResetBar() : Unit = ActionBar = 0

  var CurrentPosition : Option[Panel] = None

  //target characteristics
  def receiveDamageFromKnight(source: Knight): Unit = {
    if HP>0 then source.WeaponSlot match {
      case Some(e) =>
        val TotalDamage : Int = math.max(e.Damage - _Defense,0)
        _HP = math.max(_HP - TotalDamage,0)
      case _ => throw new WeaponUnequipped(s"${source.Name} cannot attack without a weapon")
    }
    else throw new DeadUnitException(s"${this.Name} is Dead")
  }
  def receiveDamageFromThief(source: Thief): Unit = {
    if HP>0 then source.WeaponSlot match {
      case Some(e) =>
        val TotalDamage : Int = math.max(e.Damage - _Defense,0)
        _HP = math.max(_HP - TotalDamage,0)
      case _ => throw new WeaponUnequipped(s"${source.Name} cannot attack without a weapon")
    }
    else throw new DeadUnitException(s"${this.Name} is Dead")
  }
  def receiveDamageFromArcher(source: Archer): Unit = {
    if HP>0 then source.WeaponSlot match {
      case Some(e) =>
        val TotalDamage : Int = math.max(e.Damage - _Defense,0)
        _HP = math.max(_HP - TotalDamage,0)
      case _ => throw new WeaponUnequipped(s"${source.Name} cannot attack without a weapon")
    }
    else throw new DeadUnitException(s"${this.Name} is Dead")
  }
  def receiveDamageFromWW(source: WhiteWizard): Unit = {
    if HP>0 then source.WeaponSlot match {
      case Some(e) =>
        val TotalDamage : Int = math.max(e.Damage - _Defense,0)
        _HP = math.max(_HP - TotalDamage,0)
      case _ => throw new WeaponUnequipped(s"${source.Name} cannot attack without a weapon")
    }
    else throw new DeadUnitException(s"${this.Name} is Dead")
  }
  def receiveDamageFromBW(source: BlackWizard): Unit = {
    if HP>0 then source.WeaponSlot match {
      case Some(e) =>
        val TotalDamage : Int = math.max(e.Damage - _Defense,0)
        _HP = math.max(_HP - TotalDamage,0)
      case _ => throw new WeaponUnequipped(s"${source.Name} cannot attack without a weapon")
    }
    else throw new DeadUnitException(s"${this.Name} is Dead")
  }
  def receiveDamageFromEnemy(source: Enemy): Unit = {
    if HP>0 then {val TotalDamage : Int = math.max(0,source.AttackPoints - _Defense)
    _HP = math.max(_HP - TotalDamage,0)}
    else throw new DeadUnitException(s"${this.Name} is Dead")
  }
  def HealedByPotion() : Unit = {
    _HP = math.min(HPMax,(HPMax*1.2).toInt)
  }
  def increaseDefense() : Unit = {
    _Defense = (_Defense*1.15).toInt
  }

  def equipWeaponToArcher(source: Archer): Unit = throw new InvalidInput(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToKnight(source: Knight): Unit = throw new InvalidInput(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToThief(source: Thief): Unit = throw new InvalidInput(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToBW(source: BlackWizard): Unit = throw new InvalidInput(s"${this.Name} can't be equipped as a weapon")
  
  def usePotionOnArcher(source: Archer): Unit = throw new InvalidInput(s"${this.Name} can't be consumed as a potion")
  def usePotionOnThief(source: Thief): Unit = throw new InvalidInput(s"${this.Name} can't be consumed as a potion")
  def usePotionOnKnight(source: Knight): Unit = throw new InvalidInput(s"${this.Name} can't be consumed as a potion")
  def usePotionOnWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${this.Name} can't be consumed as a potion")
  def usePotionOnBW(source: BlackWizard): Unit = throw new InvalidInput(s"${this.Name} can't be consumed as a potion")
  
  def receiveHeal(source: WhiteWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Heal")
  def receivePurification(source: WhiteWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Purification")
  def receiveMeteorite(source: BlackWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Meteorite")
  def receiveThunder(source: BlackWizard): Unit = {
    source.WeaponSlot match {
      case Some(w: MagicWeapon) if source.Mana >= 20 =>
        if source.EmpoweredSpell then {_HP = math.max(0, _HP - (w.MagicDamage*1.5).toInt)
        source.EmpoweredSpell = false}
        else _HP = math.max(0, _HP - w.MagicDamage)
        source.discountMana(20)
      case Some(w:MagicWeapon) if source.Mana < 20 =>
        throw new NotEnoughMana(s"${source.Mana} is not enough to cast Thunder")
      case Some(w) =>
        throw new InvalidWeaponToSpell(s"${this.Name} cannot cast a spell with ${w.Name}")
      case None =>
        throw new WeaponUnequipped(s"${this.Name} isn't able to attack without a weapon")
    }
  }
  
  def executeMovement(source: BlackWizard): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: WhiteWizard): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Archer): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Thief): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Knight): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Enemy): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")

  def unequipWeapon(): Unit = throw new InvalidInput(s"${this.Name} doesn't have a weapon")

  val AvailableActions : ListBuffer[String] = ListBuffer("Move","Attack")

  override def receiveDamageFromMeteorite(value: Int): Unit = _HP = math.max(0,_HP - value)