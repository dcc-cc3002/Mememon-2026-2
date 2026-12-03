package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.{AbstractMagicCharacter, MagicCharacter}

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

/** Playable Black Wizard capable of casting dark spells (Thunder and Meteorite).
 *
 * @constructor Creates a new BlackWizard with health, defense, weight, and mana attributes.
 * @param initialHp The initial and maximum health points.
 * @param initialDefense The initial defense points.
 * @param initialWeight The base weight of the black wizard.
 * @param initialMana The initial and maximum mana points.
 */
class BlackWizard(initialHp: Int, initialDefense: Int, initialWeight: Int, initialMana: Int)
  extends AbstractMagicCharacter("BlackWizard", initialHp, initialDefense, initialWeight, initialMana):

  registerAction("Meteorite")
  registerAction("Thunder")

  /** @inheritdoc */
  override protected def dispatchAction(action: Action, target: Target): Unit =
    action.executeFromBlackWizard(this, target)
