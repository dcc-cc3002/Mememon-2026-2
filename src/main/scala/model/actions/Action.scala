package cl.uchile.dcc
package model.actions

import model.interactions.{Source, Target}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy


/** Represents an executable game action dispatched from a specific unit type onto a [[Target]]. */
trait Action:

  /** Returns the identifying name of this action.
   *
   * @return The action name.
   */
  def name: String

  /** Executes this action on behalf of an [[Enemy]].
   *
   * @param source The enemy initiating the action.
   * @param target The target receiving the action.
   */
  def executeFromEnemy(source: Enemy, target: Target): Unit

  /** Executes this action on behalf of a [[Knight]].
   *
   * @param source The knight initiating the action.
   * @param target The target receiving the action.
   */
  def executeFromKnight(source: Knight, target: Target): Unit

  /** Executes this action on behalf of a [[Thief]].
   *
   * @param source The thief initiating the action.
   * @param target The target receiving the action.
   */
  def executeFromThief(source: Thief, target: Target): Unit

  /** Executes this action on behalf of an [[Archer]].
   *
   * @param source The archer initiating the action.
   * @param target The target receiving the action.
   */
  def executeFromArcher(source: Archer, target: Target): Unit

  /** Executes this action on behalf of a [[BlackWizard]].
   *
   * @param source The black wizard initiating the action.
   * @param target The target receiving the action.
   */
  def executeFromBlackWizard(source: BlackWizard, target: Target): Unit

  /** Executes this action on behalf of a [[WhiteWizard]].
   *
   * @param source The white wizard initiating the action.
   * @param target The target receiving the action.
   */
  def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit
