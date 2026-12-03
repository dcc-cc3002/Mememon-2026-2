package cl.uchile.dcc
package model.actions.actionTypes

import model.actions.{AbstractItemAction, ItemAction}
import model.entities.characters.characterTypes.*
import model.interactions.Target

/** Item action allowing a playable character to consume a [[model.items.potions.Potion]].
 *
 * @constructor Creates a new ConsumePotion action instance.
 */
class ConsumePotion extends AbstractItemAction("ConsumePotion"):

  /** @inheritdoc  */
  override def executeFromKnight(source: Knight, target: Target): Unit = target.usePotionOnKnight(source)

  /** @inheritdoc  */
  override def executeFromThief(source: Thief, target: Target): Unit = target.usePotionOnThief(source)

  /** @inheritdoc  */
  override def executeFromArcher(source: Archer, target: Target): Unit = target.usePotionOnArcher(source)

  /** @inheritdoc  */
  override def executeFromBlackWizard(source: BlackWizard, target: Target): Unit = target.usePotionOnBlackWizard(source)

  /** @inheritdoc  */
  override def executeFromWhiteWizard(source: WhiteWizard, target: Target): Unit = target.usePotionOnWhiteWizard(source) 
 


