package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractAction, Action}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.interactions.Target

/** Action representing a physical attack performed by any unit against another unit.
 *
 * @constructor Creates a new Attack action instance.
 */
class Attack extends AbstractAction("Attack") {

  /** @inheritdoc  */
  override def executeFromArcher(source: Archer, target: Target): Unit = target.receiveDamageFromArcher(source)

  /** @inheritdoc  */
  override def executeFromKnight(source: Knight, target: Target): Unit = target.receiveDamageFromKnight(source)

  /** @inheritdoc  */
  override def executeFromThief(source: Thief, target: Target): Unit = target.receiveDamageFromThief(source)

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.receiveDamageFromWhiteWizard(source)

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.receiveDamageFromBlackWizard(source)

  /** @inheritdoc  */
  override def executeFromEnemy(source: Enemy, target: Target): Unit = target.receiveDamageFromEnemy(source)

}