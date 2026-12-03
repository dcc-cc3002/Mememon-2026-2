package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractMagicAction, MagicAction}

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.interactions.Target

/** Light magic spell cast by a [[WhiteWizard]] to restore health points to an allied character.
 *
 * @constructor Creates a new Heal spell action instance.
 */
class Heal extends AbstractMagicAction("Heal"):

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.receiveHeal(source)

