package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractAction, Action}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.interactions.Target

/** Action representing the movement of a unit from its current panel to an adjacent [[model.map.Panel]].
 *
 * @constructor Creates a new Move action instance.
 */
class Move extends AbstractAction("Move"):
  /** @inheritdoc  */
  override def executeFromEnemy(source: Enemy, target: Target): Unit = target.executeMovement(source)

  /** @inheritdoc  */
  override def executeFromKnight(source: Knight, target: Target): Unit = target.executeMovement(source)

  /** @inheritdoc  */
  override def executeFromThief(source: Thief, target: Target): Unit = target.executeMovement(source)

  /** @inheritdoc  */
  override def executeFromArcher(source: Archer, target: Target): Unit = target.executeMovement(source)

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.executeMovement(source)

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.executeMovement(source)

