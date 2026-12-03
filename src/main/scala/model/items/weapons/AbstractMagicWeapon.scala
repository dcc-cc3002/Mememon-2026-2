package cl.uchile.dcc
package model.items.weapons

import model.entities.characters.Character

/** Base abstract class for magical weapons providing both physical and magical attack stats.
  *
  * @constructor Creates a new magical weapon with physical and magical attack attributes.
  * @param weaponName The display name of the weapon.
  * @param attackPoints The physical damage points of the weapon.
  * @param weaponWeight The weight of the weapon.
  * @param initialOwner The optional initial owner of the weapon.
  * @param magicAttackPoints The magical damage points of the weapon.
  */
abstract class AbstractMagicWeapon(
    weaponName: String,
    attackPoints: Int,
    weaponWeight: Int,
    initialOwner: Option[Character],
    magicAttackPoints: Int
) extends AbstractWeapon(weaponName, attackPoints, weaponWeight, initialOwner)
    with MagicWeapon:

  /** @inheritdoc */
  override def magicDamage: Int = magicAttackPoints

  /** @inheritdoc */
  override def magicDamageOption: Option[Int] = Some(magicAttackPoints)
