package cl.uchile.dcc
package model.units

import cl.uchile.dcc.model.weapons.BaseWeapon
import cl.uchile.dcc.model.units.gameUnit
import scala.collection.mutable.ListBuffer
import model.Usable

import cl.uchile.dcc.model.actions.{Action, Attack, ConsumePotion, EquipWeapon}
import cl.uchile.dcc.model.potions.BasePotion


abstract class Character(name: String,
                         initialHealth: Int,
                        defensePoints: Int,
                        weight: Int
                        ) extends gameUnit(name, initialHealth, defensePoints, weight){
  var equippedWeapon: Option[BaseWeapon] = None
  private val inventory: ListBuffer[Usable] = ListBuffer[Usable]()
  protected var magicStrenghtBonus: Double = 0.0
  private var defenseBonus: Double = 0.0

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

  def addToInventory(item: Usable): Unit = {
    inventory += item
  }
  def getInventory: List[Usable] = inventory.toList
  
  def canEquip(weapon: BaseWeapon): Boolean ={
    allowedWeapons.contains(weapon.weaponType)
  }
  private def equip(weapon: BaseWeapon): Unit = {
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

  override def equipWeapon(weapon: BaseWeapon): Unit = {
    equip(weapon)
  }
  def heal(amount: Int): Unit = {
    healthPoints = math.min(maxHealthPoints, healthPoints+math.max(0,amount))
  }
  
  
  def increaseDefenseBonus(amount: Double): Unit = {
    if(amount < 0){
      throw new IllegalArgumentException("El bonus no puede ser negativo")
    }
    defenseBonus += amount
  }
  def increaseMagicStrenghtBonus(amount: Double): Unit = {
    throw new IllegalArgumentException("Solo personajes mágicos pueden usar pociones de fuerza de magia")
  }

  override def consumeMagicStrenghtBonus(): Double = {
    val bonus = magicStrenghtBonus
    magicStrenghtBonus = 0.0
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
  override def recoverMana(amount: Int): Unit = {
    throw new IllegalArgumentException("El personaje no puede recuperar maná")
  }

  override def receiveHeal(amount: Int): Unit = {
    heal(amount)
  }

  override def maxActionBar: Double = {
    weight + equippedWeapon.map(_.weight*0.5).getOrElse(0.0)
  }
}