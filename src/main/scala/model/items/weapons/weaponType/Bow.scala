package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.{AbstractWeapon, Weapon}

/** Ranged physical weapon equippable by archers, knights, and white wizards.
 *
 * @constructor Creates a new Bow with the specified physical attack points, weight, and owner.
 * @param attackPoints The physical attack points of the bow.
 * @param weaponWeight The weight of the bow.
 * @param initialOwner The optional initial owner of the bow.
 */
class Bow(attackPoints: Int, weaponWeight: Int, initialOwner: Option[Character])
  extends AbstractWeapon("Bow", attackPoints, weaponWeight, initialOwner):

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")
