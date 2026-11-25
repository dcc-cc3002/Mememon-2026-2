package cl.uchile.dcc
package model.actions

import model.units.{Character, UnitsCommon}

/** Contract for the entities that can receive actions (units, panels, weapons and potions). */
trait Target {
  /** Receives an attack from the source. Returns true if the effect is applied. */
  def receivesAttack(source: Source): Boolean
  /** Receives a unit that moves into it. Returns true if the effect is applied. */
  def receivesMove(unit: UnitsCommon): Boolean
  /** Receives a character that wants to equip this target. Returns true if the effect is applied. */
  def receivesEquipWeapon(character: Character): Boolean
  /** Receives a character that wants to consume this target. Returns true if the effect is applied. */
  def receivesConsumePotion(character: Character): Boolean
  /** Receives a Thunder spell from the source. Returns true if the effect is applied. */
  def receivesThunder(source: Source): Boolean
  /** Receives a Meteor spell from the source. Returns true if the effect is applied. */
  def receivesMeteor(source: Source): Boolean
  /** Receives a Heal spell from the source. Returns true if the effect is applied. */
  def receivesHeal(source: Source): Boolean
  /** Receives a Purify spell from the source. Returns true if the effect is applied. */
  def receivesPurify(source: Source): Boolean
}