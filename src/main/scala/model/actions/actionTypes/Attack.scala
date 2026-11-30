package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractAction, Action}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.interactions.Target

class Attack extends AbstractAction("Attack"):
  override def executeFromArcher(source: Archer, target: Target): Unit = target.receiveDamageFromArcher(source)
  override def executeFromKnight(source: Knight, target: Target): Unit = target.receiveDamageFromKnight(source)
  override def executeFromThief(source: Thief, target: Target): Unit = target.receiveDamageFromThief(source)
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.receiveDamageFromWW(source)
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.receiveDamageFromBW(source)
  override def executeFromEnemy(source: Enemy, target: Target): Unit = target.receiveDamageFromEnemy(source)

