package cl.uchile.dcc
package model.actions

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.exceptions.InvalidInput
import cl.uchile.dcc.model.interactions.Target

/** Base abstract implementation for game actions providing default rejection behavior.
 *
 * Subclasses override only the source types permitted to execute the specific action.
 *
 * @constructor Creates an action with the given name.
 * @param actionName The unique name identifying the action.
 */
class AbstractAction(actionName:String) extends Action:

  /** @inheritdoc  */
  override def name: String = actionName
  
  /** @inheritdoc  */
  override def executeFromEnemy(source: Enemy, target: Target): Unit =
    throw new InvalidInput(s"${source.name} cannot perform $name")
  
  /** @inheritdoc  */
  override def executeFromKnight(source: Knight, target: Target): Unit =
    throw new InvalidInput(s"${source.name} cannot perform $name")
  
  /** @inheritdoc  */
  override def executeFromThief(source: Thief, target: Target): Unit =
    throw new InvalidInput(s"${source.name} cannot perform $name")
  
  /** @inheritdoc  */
  override def executeFromArcher(source: Archer, target: Target): Unit =
    throw new InvalidInput(s"${source.name} cannot perform $name")
  
  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit =
    throw new InvalidInput(s"${source.name} cannot perform $name")
  
  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit =
    throw new InvalidInput(s"${source.name} cannot perform $name")
