package cl.uchile.dcc
package factory

import cl.uchile.dcc.item.Item
import cl.uchile.dcc.potions.{HealthPotion, MagicStrengthPotion, ManaPotion, StrengthPotion}
import cl.uchile.dcc.weapons.common.{Sword, Dagger, Bow}
import cl.uchile.dcc.weapons.magical.{Staff, Wand}


/**
 * defines interface for an item factory
 * necessary for weapons and potions
 */

trait ItemFactory {
  /** creates a new item */
  def makeItem(): Item
}

/** define a factory to create a sword */
class SwordFactory extends ItemFactory {
  override def makeItem(): Item = new Sword
}

/** define a factory to create a dagger */
class DaggerFactory extends ItemFactory {
  override def makeItem(): Item = new Dagger
}

/** define a factory to create a bow */
class BowFactory extends ItemFactory {
  override def makeItem(): Item = new Bow
}

/** define a factory to create a wand */
class WandFactory extends ItemFactory {
  override def makeItem(): Item = new Wand
}

/** define a factory to create a health potion */
class HealthPotionFactory extends ItemFactory {
  override def makeItem(): Item = new HealthPotion
}

/** define a factory to create a magical strength potion */
class MagicStrengthPotionFactory extends ItemFactory {
  override def makeItem(): Item = new MagicStrengthPotion
}

/** define a factory to create a mana potion */
class ManaPotionFactory extends ItemFactory {
  override def makeItem(): Item = new ManaPotion
}

/** define a factory to create a common strength potion */
class StrengthPotionFactory extends ItemFactory {
  override def makeItem(): Item = new StrengthPotion()
}


