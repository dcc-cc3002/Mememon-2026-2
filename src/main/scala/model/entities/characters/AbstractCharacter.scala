package cl.uchile.dcc
package model.entities.characters

import model.entities.AbstractEntity
import model.entities.characters.characterTypes.WhiteWizard
import model.items.Item
import model.items.weapons.Weapon

import scala.collection.mutable

/** Base abstract class for playable characters managing weapon slots, inventory, and healing.
  *
  * @constructor Creates a new playable character with the given base stats.
  * @param characterName The class/display name of the character.
  * @param initialHp The initial and maximum health points.
  * @param initialDefense The initial defense points.
  * @param initialWeight The base weight of the character.
  */
abstract class AbstractCharacter(
    characterName: String,
    initialHp: Int,
    initialDefense: Int,
    initialWeight: Int
) extends AbstractEntity(characterName, initialHp, initialDefense, initialWeight)
    with Character:
  private var _weaponSlot: Option[Weapon] = None
  private val _inventory: mutable.Set[Item] = mutable.LinkedHashSet.empty[Item]

  registerAction("EquipWeapon")
  registerAction("UnequipWeapon")
  registerAction("ConsumePotion")

  /** @inheritdoc */
  override def weaponSlot: Option[Weapon] = _weaponSlot

  /** @inheritdoc */
  override private[model] def equipWeapon(weapon: Weapon): Unit =
    _weaponSlot.foreach(_.clearOwner())
    _weaponSlot = Some(weapon)
    _inventory -= weapon

  /** @inheritdoc */
  override def inventory: Set[Item] = _inventory.toSet

  /** @inheritdoc */
  override def addToInventory(item: Item): Unit =
    _inventory += item

  /** @inheritdoc */
  override def removeFromInventory(item: Item): Unit =
    _inventory -= item

  /** @inheritdoc */
  override def maxActionBar: Double =
    weight + _weaponSlot.map(_.weight * 0.5).getOrElse(0.0)

  /** @inheritdoc */
  override def unequipWeapon(): Unit =
    ensureAlive()
    _weaponSlot.foreach { w =>
      w.clearOwner()
      _inventory += w
    }
    _weaponSlot = None

  /** @inheritdoc */
  override def healedByPotion(): Unit =
    ensureAlive()
    restoreHp((maxHp * 0.2).toInt)

  /** @inheritdoc */
  override def increaseDefense(): Unit =
    ensureAlive()
    scaleDefense(1.15)

  /** @inheritdoc */
  override def receiveHeal(source: WhiteWizard): Unit =
    ensureAlive()
    source.castSpell(15) { (magicDamage, multiplier) =>
      val baseHealing = maxHp / 5 + magicDamage / 4
      val totalHealing = (baseHealing * multiplier).toInt
      restoreHp(totalHealing)
    }
