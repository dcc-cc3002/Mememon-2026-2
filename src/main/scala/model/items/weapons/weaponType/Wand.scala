package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.{AbstractMagicWeapon, MagicWeapon}

/** Magical wand equippable by archers, white wizards, and black wizards.
 *
 * @constructor Creates a new Wand with physical and magical attack attributes.
 * @param attackPoints The physical attack points of the wand.
 * @param weaponWeight The weight of the wand.
 * @param initialOwner The optional initial owner of the wand.
 * @param magicAttackPoints The magical attack points of the wand.
 */
class Wand(
            attackPoints: Int,
            weaponWeight: Int,
            initialOwner: Option[Character],
            magicAttackPoints: Int
          ) extends AbstractMagicWeapon("Wand", attackPoints, weaponWeight, initialOwner, magicAttackPoints):

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit = assignTo(source)
