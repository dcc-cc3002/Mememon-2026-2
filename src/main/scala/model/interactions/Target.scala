package cl.uchile.dcc
package model.interactions

import model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

import cl.uchile.dcc.model.entities.characters.Character
import cl.uchile.dcc.model.entities.enemy.Enemy

/** Represents any game element capable of receiving dispatched actions from a [[Source]]. */
trait Target:

  /** Receives a physical weapon attack initiated by a [[Knight]].
   *
   * @param source The attacking knight.
   */
  def receiveDamageFromKnight(source: Knight): Unit

  /** Receives a physical weapon attack initiated by a [[Thief]].
   *
   * @param source The attacking thief.
   */
  def receiveDamageFromThief(source: Thief): Unit

  /** Receives a physical weapon attack initiated by an [[Archer]].
   *
   * @param source The attacking archer.
   */
  def receiveDamageFromArcher(source: Archer): Unit

  /** Receives a physical weapon attack initiated by a [[WhiteWizard]].
   *
   * @param source The attacking white wizard.
   */
  def receiveDamageFromWhiteWizard(source: WhiteWizard): Unit

  /** Receives a physical weapon attack initiated by a [[BlackWizard]].
   *
   * @param source The attacking black wizard.
   */
  def receiveDamageFromBlackWizard(source: BlackWizard): Unit

  /** Receives a direct physical attack initiated by an [[Enemy]].
   *
   * @param source The attacking enemy.
   */
  def receiveDamageFromEnemy(source: Enemy): Unit

  /** Equips this target (if it is a compatible weapon) onto an [[Archer]].
   *
   * @param source The archer equipping the weapon.
   */
  def equipWeaponToArcher(source: Archer): Unit

  /** Equips this target (if it is a compatible weapon) onto a [[Knight]].
   *
   * @param source The knight equipping the weapon.
   */
  def equipWeaponToKnight(source: Knight): Unit

  /** Equips this target (if it is a compatible weapon) onto a [[Thief]].
   *
   * @param source The thief equipping the weapon.
   */
  def equipWeaponToThief(source: Thief): Unit

  /** Equips this target (if it is a compatible weapon) onto a [[WhiteWizard]].
   *
   * @param source The white wizard equipping the weapon.
   */
  def equipWeaponToWhiteWizard(source: WhiteWizard): Unit

  /** Equips this target (if it is a compatible weapon) onto a [[BlackWizard]].
   *
   * @param source The black wizard equipping the weapon.
   */
  def equipWeaponToBlackWizard(source: BlackWizard): Unit

  /** Applies this target (if it is a valid potion) to an [[Archer]].
   *
   * @param source The archer consuming the potion.
   */
  def usePotionOnArcher(source: Archer): Unit

  /** Applies this target (if it is a valid potion) to a [[Thief]].
   *
   * @param source The thief consuming the potion.
   */
  def usePotionOnThief(source: Thief): Unit

  /** Applies this target (if it is a valid potion) to a [[Knight]].
   *
   * @param source The knight consuming the potion.
   */
  def usePotionOnKnight(source: Knight): Unit

  /** Applies this target (if it is a valid potion) to a [[WhiteWizard]].
   *
   * @param source The white wizard consuming the potion.
   */
  def usePotionOnWhiteWizard(source: WhiteWizard): Unit

  /** Applies this target (if it is a valid potion) to a [[BlackWizard]].
   *
   * @param source The black wizard consuming the potion.
   */
  def usePotionOnBlackWizard(source: BlackWizard): Unit

  /** Receives the light spell Heal cast by a [[WhiteWizard]].
   *
   * @param source The white wizard casting Heal.
   */
  def receiveHeal(source: WhiteWizard): Unit

  /** Receives the light spell Purify cast by a [[WhiteWizard]].
   *
   * @param source The white wizard casting Purify.
   */
  def receivePurification(source: WhiteWizard): Unit

  /** Receives the dark area spell Meteorite cast by a [[BlackWizard]].
   *
   * @param source The black wizard casting Meteorite.
   */
  def receiveMeteorite(source: BlackWizard): Unit

  /** Receives the dark single-target spell Thunder cast by a [[BlackWizard]].
   *
   * @param source The black wizard casting Thunder.
   */
  def receiveThunder(source: BlackWizard): Unit

  /** Moves a [[BlackWizard]] into this target (if it is an adjacent panel).
   *
   * @param source The black wizard attempting to move.
   */
  def executeMovement(source: BlackWizard): Unit

  /** Moves a [[WhiteWizard]] into this target (if it is an adjacent panel).
   *
   * @param source The white wizard attempting to move.
   */
  def executeMovement(source: WhiteWizard): Unit

  /** Moves an [[Archer]] into this target (if it is an adjacent panel).
   *
   * @param source The archer attempting to move.
   */
  def executeMovement(source: Archer): Unit

  /** Moves a [[Thief]] into this target (if it is an adjacent panel).
   *
   * @param source The thief attempting to move.
   */
  def executeMovement(source: Thief): Unit

  /** Moves a [[Knight]] into this target (if it is an adjacent panel).
   *
   * @param source The knight attempting to move.
   */
  def executeMovement(source: Knight): Unit

  /** Moves an [[Enemy]] into this target (if it is an adjacent panel).
   *
   * @param source The enemy attempting to move.
   */
  def executeMovement(source: Enemy): Unit

  /** Unequips the weapon currently held by this target (if it is a character). */
  def unequipWeapon(): Unit
