package cl.uchile.dcc
package model.actions

import model.interactions.{Source, Target}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy




trait Action(val Name : String):
  def executeFromEnemy(source: Enemy, target: Target): Unit

  def executeFromKnight(source: Knight, target: Target): Unit

  def executeFromThief(source: Thief, target: Target): Unit

  def executeFromArcher(source: Archer, target: Target): Unit

  def executeFromBlackWizard(source: BlackWizard, target: Target): Unit

  def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit