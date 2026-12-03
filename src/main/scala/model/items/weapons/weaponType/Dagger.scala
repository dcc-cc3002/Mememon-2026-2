package cl.uchile.dcc
package model.items.weapons.weaponType

import model.entities.characters.Character
import model.entities.characters.characterTypes.*
import model.exceptions.InvalidWeapon
import model.items.weapons.{AbstractWeapon, Weapon}

/** Light melee weapon equippable by knights, thieves, and black wizards.
 *
 * @constructor Creates a new Dagger with the specified physical attack points, weight, and owner.
 * @param attackPoints The physical attack points of the dagger.
 * @param weaponWeight The weight of the dagger.
 * @param initialOwner The optional initial owner of the dagger.
 */
class Dagger(attackPoints: Int, weaponWeight: Int, initialOwner: Option[Character])
  extends AbstractWeapon("Dagger", attackPoints, weaponWeight, initialOwner):

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit = assignTo(source)

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidWeapon(s"${source.name} cannot equip $name")

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit = assignTo(source)
