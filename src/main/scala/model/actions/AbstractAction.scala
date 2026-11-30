package cl.uchile.dcc
package model.actions

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.exceptions.InvalidSource
import cl.uchile.dcc.model.interactions.Target

class AbstractAction(Name:String) extends Action(Name):
  def executeFromEnemy(source: Enemy, target: Target): Unit = throw new InvalidSource(s"${this.Name} cannot do this action")

  def executeFromKnight(source: Knight, target: Target): Unit = throw new InvalidSource(s"${this.Name} cannot do this action")

  def executeFromThief(source: Thief, target: Target): Unit = throw new InvalidSource(s"${this.Name} cannot do this action")

  def executeFromArcher(source: Archer, target: Target): Unit = throw new InvalidSource(s"${this.Name} cannot do this action")

  def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = throw new InvalidSource(s"${this.Name} cannot do this action")

  def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = throw new InvalidSource(s"${this.Name} cannot do this action")
