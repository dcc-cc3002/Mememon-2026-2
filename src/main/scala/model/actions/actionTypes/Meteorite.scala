package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractMagicAction, MagicAction}
import model.entities.characters.characterTypes.BlackWizard
import model.interactions.Target

/** Dark magic area-of-effect spell cast by a [[BlackWizard]] targeting a [[model.map.Panel]].
 *
 * @constructor Creates a new Meteorite spell action instance.
 */
class Meteorite extends AbstractMagicAction("Meteorite"):

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.receiveMeteorite(source)

