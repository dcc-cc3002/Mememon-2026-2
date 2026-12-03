package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.{AbstractPotion, Potion}

import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}

/** Magic potion that restores 30% of the consuming magic character's maximum mana points.
 *
 * @constructor Creates a new RestoreMana potion instance.
 */
class RestoreMana extends AbstractPotion("RestoreMana"):

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    applyAndConsume(source)(source.restoreManaByPotion())

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    applyAndConsume(source)(source.restoreManaByPotion())
