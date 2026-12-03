package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractItemAction, ItemAction}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.exceptions.InvalidInput
import cl.uchile.dcc.model.interactions.Target

/** Item action allowing a playable character to unequip their currently equipped weapon.
 *
 * @constructor Creates a new UnequipWeapon action instance.
 */
class UnequipWeapon extends AbstractItemAction("UnequipWeapon"):

  private def unequipSelf(source: Target, target: Target): Unit =
    if source == target then target.unequipWeapon()
    else throw new InvalidInput("A character can only unequip its own weapon")

  /** @inheritdoc  */
  override def executeFromKnight(source: Knight, target: Target): Unit = unequipSelf(source,target)

  /** @inheritdoc  */
  override def executeFromThief(source: Thief, target: Target): Unit = unequipSelf(source,target)

  /** @inheritdoc  */
  override def executeFromArcher(source: Archer, target: Target): Unit = unequipSelf(source,target)

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = unequipSelf(source,target)

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = unequipSelf(source,target)
