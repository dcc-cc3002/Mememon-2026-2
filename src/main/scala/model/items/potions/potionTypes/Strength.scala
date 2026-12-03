package cl.uchile.dcc
package model.items.potions.potionTypes

import model.items.potions.{AbstractPotion, Potion}

import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

/** Common potion that increases the consuming character's defense by 15%.
 *
 * @constructor Creates a new Strength potion instance.
 */
class Strength extends AbstractPotion("Strength"):

  /** @inheritdoc */
  override def usePotionOnArcher(source: Archer): Unit =
    applyAndConsume(source)(source.increaseDefense())

  /** @inheritdoc */
  override def usePotionOnThief(source: Thief): Unit =
    applyAndConsume(source)(source.increaseDefense())

  /** @inheritdoc */
  override def usePotionOnKnight(source: Knight): Unit =
    applyAndConsume(source)(source.increaseDefense())

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    applyAndConsume(source)(source.increaseDefense())

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    applyAndConsume(source)(source.increaseDefense())
