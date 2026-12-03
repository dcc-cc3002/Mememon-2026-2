package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.{AbstractWeapon, Weapon}

/** Standard melee weapon equippable by archers, knights, and thieves.
 *
 * @constructor Creates a new Sword with the specified physical attack points, weight, and owner.
 * @param attackPoints The physical attack points of the sword.
 * @param weaponWeight The weight of the sword.
 * @param initialOwner The optional initial owner of the sword.
 */
class Sword(attackPoints: Int, weaponWeight: Int, initialOwner: Option[Character])
  extends AbstractWeapon("Sword", attackPoints, weaponWeight, initialOwner):

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")
