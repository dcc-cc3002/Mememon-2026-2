package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractAction, Action}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.interactions.Target

class Move extends AbstractAction("Move"):
  override def executeFromEnemy(source: Enemy, target: Target): Unit = target.executeMovement(source)
  override def executeFromKnight(source: Knight, target: Target): Unit = target.executeMovement(source)
  override def executeFromThief(source: Thief, target: Target): Unit = target.executeMovement(source)
  override def executeFromArcher(source: Archer, target: Target): Unit = target.executeMovement(source)
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.executeMovement(source)
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.executeMovement(source)

