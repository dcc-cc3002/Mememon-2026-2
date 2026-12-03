package cl.uchile.dcc
package model.entities.characters.characterTypes

import model.entities.characters.{AbstractMagicCharacter, MagicCharacter}

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.exceptions.DeadUnitException
import cl.uchile.dcc.model.interactions.Target

/** Playable White Wizard capable of casting light spells (Heal and Purify).
 *
 * @constructor Creates a new WhiteWizard with health, defense, weight, and mana attributes.
 * @param initialHp The initial and maximum health points.
 * @param initialDefense The initial defense points.
 * @param initialWeight The base weight of the white wizard.
 * @param initialMana The initial and maximum mana points.
 */
class WhiteWizard(initialHp: Int, initialDefense: Int, initialWeight: Int, initialMana: Int)
  extends AbstractMagicCharacter("WhiteWizard", initialHp, initialDefense, initialWeight, initialMana):

  registerAction("Purify")
  registerAction("Heal")

  /** @inheritdoc */
  override protected def dispatchAction(action: Action, target: Target): Unit =
    action.executeFromWhiteWizard(this, target)
