package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.{AbstractPotion, Potion}

import cl.uchile.dcc.model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}

/** Magic potion that empowers the consuming wizard's next spell by 50%.
 *
 * @constructor Creates a new MagicStrength potion instance.
 */
class MagicStrength extends AbstractPotion("MagicStrength"):

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    applyAndConsume(source)(source.activateEmpowerment())

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    applyAndConsume(source)(source.activateEmpowerment())
