package cl.uchile.dcc
package model.entities

import model.actions.Action
import model.interactions.Target

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.exceptions.{InvalidPanelToMove, InvalidSpell, InvalidTarget, WeaponUnequipped}
import cl.uchile.dcc.model.map.Panel

abstract class AbstractEntity(val Name:String,protected var _HP:Int,protected var _Defense:Int,protected var _Weight:Int) extends Entity:
  def HP : Int = _HP
  def Defense : Int = _Defense
  def Weight : Int = _Weight
  
  def Damage : Int = 0 //Default, to check better if someone have a weapon or if It's an enemy

  private var ActionBar : Int = 0
  def ShowActionBar : Int = ActionBar
  def AddBar(value:Int): Unit = if value>0 then ActionBar += value
  def ResetBar() : Unit = ActionBar = 0

  var CurrentPosition : Panel = new Panel(0,0) //default, has to change when an entity enters into a MapPanel 

  def receiveDamageFromKnight(source: Knight): Unit = {
    val TotalDamage : Int = math.max(0,source.Damage - _Defense)
    if source.getWeaponSlot.isDefined then _HP = math.max(_HP - TotalDamage,0)
    else throw new WeaponUnequipped(s"${source.Name} doesn't have a Weapon to Attack")
  }
  def receiveDamageFromThief(source: Thief): Unit = {
    val TotalDamage : Int = math.max(0,source.Damage - _Defense)
    if source.getWeaponSlot.isDefined then _HP = math.max(_HP - TotalDamage,0)
    else throw new WeaponUnequipped(s"${source.Name} doesn't have a Weapon to Attack")
  }
  def receiveDamageFromArcher(source: Archer): Unit = {
    val TotalDamage : Int = math.max(0,source.Damage - _Defense)
    if source.getWeaponSlot.isDefined then _HP = math.max(_HP - TotalDamage,0)
    else throw new WeaponUnequipped(s"${source.Name} doesn't have a Weapon to Attack")
  }
  def receiveDamageFromWW(source: WhiteWizard): Unit = {
    val TotalDamage : Int = math.max(0,source.Damage - _Defense)
    if source.getWeaponSlot.isDefined then _HP = math.max(_HP - TotalDamage,0)
    else throw new WeaponUnequipped(s"${source.Name} doesn't have a Weapon to Attack")
  }
  def receiveDamageFromBW(source: BlackWizard): Unit = {
    val TotalDamage : Int = math.max(0,source.Damage - _Defense)
    if source.getWeaponSlot.isDefined then _HP = math.max(_HP - TotalDamage,0)
    else throw new WeaponUnequipped(s"${source.Name} doesn't have a Weapon to Attack")
  }
  def receiveDamageFromEnemy(source: Enemy): Unit = {
    val TotalDamage : Int = math.max(0,source.Damage - _Defense)
    _HP = math.max(_HP - TotalDamage,0)
  }
  
  def equipWeaponToArcher(source: Archer): Unit = throw new InvalidTarget(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToKnight(source: Knight): Unit = throw new InvalidTarget(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToThief(source: Thief): Unit = throw new InvalidTarget(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToWW(source: WhiteWizard): Unit = throw new InvalidTarget(s"${this.Name} can't be equipped as a weapon")
  def equipWeaponToBW(source: BlackWizard): Unit = throw new InvalidTarget(s"${this.Name} can't be equipped as a weapon")
  
  def usePotionOnArcher(source: Archer): Unit = throw new InvalidTarget(s"${this.Name} can't be consumed as a potion")
  def usePotionOnThief(source: Thief): Unit = throw new InvalidTarget(s"${this.Name} can't be consumed as a potion")
  def usePotionOnKnight(source: Knight): Unit = throw new InvalidTarget(s"${this.Name} can't be consumed as a potion")
  def usePotionOnWW(source: WhiteWizard): Unit = throw new InvalidTarget(s"${this.Name} can't be consumed as a potion")
  def usePotionOnBW(source: BlackWizard): Unit = throw new InvalidTarget(s"${this.Name} can't be consumed as a potion")
  
  def receiveHeal(source: WhiteWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Heal")
  def receivePurification(source: WhiteWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Purification")
  def receiveMeteorite(source: BlackWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Meteorite")
  def receiveThunder(source: BlackWizard): Unit = throw new InvalidSpell(s"${this.Name} can't receive Thunder")
  
  def executeMovement(source: BlackWizard): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: WhiteWizard): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Archer): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Thief): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Knight): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
  def executeMovement(source: Enemy): Unit = throw new InvalidPanelToMove(s"${this.Name} cannot be a new Position")
