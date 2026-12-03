package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.{AbstractPotion, Potion}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.exceptions.InvalidInput

/** Common potion that restores 20% of the consuming character's maximum health points.
 *
 * @constructor Creates a new Healing potion instance.
 */
class Healing extends AbstractPotion("Healing"):

  /** @inheritdoc */
  override def usePotionOnArcher(source: Archer): Unit =
    applyAndConsume(source)(source.healedByPotion())

  /** @inheritdoc */
  override def usePotionOnThief(source: Thief): Unit =
    applyAndConsume(source)(source.healedByPotion())

  /** @inheritdoc */
  override def usePotionOnKnight(source: Knight): Unit =
    applyAndConsume(source)(source.healedByPotion())

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    applyAndConsume(source)(source.healedByPotion())

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    applyAndConsume(source)(source.healedByPotion())
