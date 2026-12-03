package cl.uchile.dcc
package model.items

import model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}

import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.exceptions.InvalidInput

/** Base abstract class for all items providing default rejection for unsupported target actions.
 *
 * @constructor Creates an item with the specified name.
 * @param itemName The name of the item.
 */
abstract class AbstractItem(itemName: String) extends Item:

  /** @inheritdoc */
  override def name: String = itemName

  /** @inheritdoc */
  override def receiveDamageFromKnight(source: Knight): Unit =
    throw new InvalidInput(s"$name cannot receive damage")

  /** @inheritdoc */
  override def receiveDamageFromThief(source: Thief): Unit =
    throw new InvalidInput(s"$name cannot receive damage")

  /** @inheritdoc */
  override def receiveDamageFromArcher(source: Archer): Unit =
    throw new InvalidInput(s"$name cannot receive damage")

  /** @inheritdoc */
  override def receiveDamageFromWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"$name cannot receive damage")

  /** @inheritdoc */
  override def receiveDamageFromBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"$name cannot receive damage")

  /** @inheritdoc */
  override def receiveDamageFromEnemy(source: Enemy): Unit =
    throw new InvalidInput(s"$name cannot receive damage")

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit =
    throw new InvalidInput(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit =
    throw new InvalidInput(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit =
    throw new InvalidInput(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def usePotionOnArcher(source: Archer): Unit =
    throw new InvalidInput(s"${source.name} cannot consume $name")

  /** @inheritdoc */
  override def usePotionOnThief(source: Thief): Unit =
    throw new InvalidInput(s"${source.name} cannot consume $name")

  /** @inheritdoc */
  override def usePotionOnKnight(source: Knight): Unit =
    throw new InvalidInput(s"${source.name} cannot consume $name")

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot consume $name")

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot consume $name")

  /** @inheritdoc */
  override def receiveHeal(source: WhiteWizard): Unit =
    throw new InvalidInput(s"$name cannot be healed")

  /** @inheritdoc */
  override def receivePurification(source: WhiteWizard): Unit =
    throw new InvalidInput(s"$name cannot be purified")

  /** @inheritdoc */
  override def receiveMeteorite(source: BlackWizard): Unit =
    throw new InvalidInput(s"$name cannot be targeted by Meteorite")

  /** @inheritdoc */
  override def receiveThunder(source: BlackWizard): Unit =
    throw new InvalidInput(s"$name cannot be targeted by Thunder")

  /** @inheritdoc */
  override def executeMovement(source: BlackWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot move onto $name")

  /** @inheritdoc */
  override def executeMovement(source: WhiteWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot move onto $name")

  /** @inheritdoc */
  override def executeMovement(source: Archer): Unit =
    throw new InvalidInput(s"${source.name} cannot move onto $name")

  /** @inheritdoc */
  override def executeMovement(source: Thief): Unit =
    throw new InvalidInput(s"${source.name} cannot move onto $name")

  /** @inheritdoc */
  override def executeMovement(source: Knight): Unit =
    throw new InvalidInput(s"${source.name} cannot move onto $name")

  /** @inheritdoc */
  override def executeMovement(source: Enemy): Unit =
    throw new InvalidInput(s"${source.name} cannot move onto $name")

  /** @inheritdoc */
  override def unequipWeapon(): Unit =
    throw new InvalidInput(s"$name is not a character with an equipped weapon")
