package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractMagicAction, MagicAction}
import model.entities.characters.characterTypes.BlackWizard
import model.interactions.Target

/** Dark magic spell cast by a [[BlackWizard]] to deal single-target magical damage.
 *
 * @constructor Creates a new Thunder spell action instance.
 */
class Thunder extends AbstractMagicAction("Thunder"):

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.receiveThunder(source)


