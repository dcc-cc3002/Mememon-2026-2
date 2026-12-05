package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.weapons.BaseWeapon
import cl.uchile.dcc.model.units.Unit
import scala.collection.mutable.ListBuffer
import model.Usable

import cl.uchile.dcc.model.actions.{Action, Attack, ConsumePotion, EquipWeapon, Move}
import cl.uchile.dcc.model.potions.BasePotion


abstract class Character(name: String,
                        healthPoints: Int,
                        defensePoints: Int,
                        weight: Int
                        ) extends Unit(name, healthPoints, defensePoints, weight){
  var equippedWeapon: Option[BaseWeapon] = None
  private val inventory: ListBuffer[Usable] = ListBuffer()
  val bonusMagicStrength: Double = 0.0
  val defenseBonus: Double = 0.0

  def allowedWeapons: Set[String]

  override def actions: List[Action] = {
    List(new Attack, new EquipWeapon, new ConsumePotion)
  }
  override def physicalAttackPoints: Int = {
    equippedWeapon.map(_.attackPoints).getOrElse{
      throw new IllegalArgumentException("El personaje no tiene armas equipadas")
    }
  }
  override def magicAttackPoints: Int = {
    equippedWeapon.map(_.magicAttackPoints).getOrElse(0)
  }
  override def effectiveDefensePoints: Int ={
    (defensePoints*(defenseBonus+1)).toInt
  }

  def addToInventory(item: Usable): scala.Unit = {
    inventory += item
  }
  
  def canEquip(weapon: BaseWeapon): Boolean ={
    allowedWeapons.contains(weapon.weaponType)
  }
  def equip(weapon: BaseWeapon): scala.Unit = {
    if(!inventory.contains(weapon)) {
      throw new IllegalArgumentException("El arma no está en el inventario")
    }
    if(!canEquip(weapon)) {
      throw new IllegalArgumentException("Arma incompatible")
    }

    if (weapon.owner.exists(_!= this)){
      throw new IllegalArgumentException("Esta arma le pertenece a otro personaje")
    }

    equippedWeapon.foreach(_.owner= None)
    equippedWeapon = Some(weapon)
    weapon.owner = Some(this)
  }

  override def equipWeapon(weapon: BaseWeapon): scala.Unit = {
    equip(weapon)
  }
  def heal(amount: Int): scala.Unit = {
    healthPoints = math.min(maxHealthPoints, healthPoints+math.max(0,amount))
  }
  def increaseDefenseBonus(amount: Double): Unit = {
    defenseBonus += amount
  }
  def increaseMagicStrengthBonus(amount: Double): Unit = {
    throw new IllegalArgumentException("Solo personajes mágicos pueden usar pociones de fuerza de magia")
  }

  override def consumeMagicStrengthBonus(): Double = {
    val bonus = magicStrengthBonus
    magicStrengthBonus = 0.0
    bonus
  }

  override def consumePotion(potion: BasePotion): Unit = {
    if(!inventory.contains(potion)){
      throw new IllegalArgumentException("La poción no está en el inventario")
    }
    potion.applyEffect(this)
    inventory -= potion
  }
  def maxManaPoints: Int = 0
  def recoverMana(amount: Int): Unit = {
    throw new IllegalArgumentException("El personaje no puede recuperar maná")
  }

  override def receiveHeal(amount: Int): Unit = {
    heal(amount)
  }
  
}