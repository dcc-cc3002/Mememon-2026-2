package cl.uchile.dcc
package model

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.potions.BasePotion
import cl.uchile.dcc.model.weapons.BaseWeapon
import model.units.gameUnit

/** The origin of an action
 * A soucr has a name, a list of actions that can perform and can execute them on a target */

trait Source {
  def name: String;
  def actions: List[Action]
  def physicalAttackPoints: Int = {
    throw new IllegalArgumentException("El source no puede realizar ataques físicos")
  }
  def magicAttackPoints: Int = 0
  def allowedSpellTypes: Set[String] = Set.empty
  
  def movingUnit: gameUnit =
    throw new IllegalArgumentException("El source no puede moverse")
  def equipWeapon(weapon: BaseWeapon): Unit =
    throw new IllegalArgumentException("El source no puede equipar armas")
  def consumePotion(potion: BasePotion): Unit =
    throw new IllegalArgumentException("El source no puede consumir pociones")
  def useMana(amount: Int): Unit =
    throw new IllegalArgumentException("EL source no puede gastar maná")
  def recoverMana(amount: Int): Unit =
    throw new IllegalArgumentException("El source no puede recuperar maná")
    
  def consumeMagicStrenghtBonus(): Double = 0.0

  def getAction(id: String): Option[Action] = {
    actions.find(_.id == id)
  }
  def executeAction(id: String, target: Target): Unit = {
    val action = getAction(id).getOrElse {
      throw new IllegalArgumentException("Acción no encontrada: " + id)
    }
    action.doAction(this, target)
  }
}