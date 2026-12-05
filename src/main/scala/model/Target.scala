package cl.uchile.dcc
package model

import cl.uchile.dcc.model.actions.Action

trait Target {
  def receiveAttack(source: Source): scala.Unit =
    throw new IllegalArgumentException("EL objetivo no puede recibir ataques")
  
  def receiveMove(source: Source, row: Int, column: Int): Unit =
    throw new IllegalArgumentException("El objetivo no puede recibir movimiento")
    
  def receivePotion(source: Source): Unit = 
    throw new IllegalArgumentException("El objetivo no puede recibir pociones")
  
  def receiveSpell(source: Source, spell: Spell): Unit =
    throw new IllegalArgumentException("El objetivo no puede recibir hechizos")
  
  def receiveEquipWeapon(source: Source): Unit =
    throw new IllegalArgumentException("El objetivo no puede recibir armas")
    
  
}