package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractMagicAction, MagicAction}

import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.interactions.Target

/** Light magic spell cast by a [[WhiteWizard]] to damage an [[model.entities.enemy.Enemy]].
 *
 * @constructor Creates a new Purify spell action instance.
 */
class Purify extends AbstractMagicAction("Purify"):

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.receivePurification(source)

