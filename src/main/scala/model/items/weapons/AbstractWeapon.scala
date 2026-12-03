package cl.uchile.dcc
package model.items.weapons

import model.entities.characters.Character
import model.items.AbstractItem

/** Base abstract class for weapons storing attack power, weight, and owner state.
 *
 * @constructor Creates a new weapon with the specified stats and optional initial owner.
 * @param weaponName The display name of the weapon.
 * @param attackPoints The physical damage points of the weapon.
 * @param weaponWeight The weight of the weapon.
 * @param initialOwner The optional initial owner of the weapon.
 */
abstract class AbstractWeapon(
                               weaponName: String,
                               attackPoints: Int,
                               weaponWeight: Int,
                               initialOwner: Option[Character]
                             ) extends AbstractItem(weaponName)
  with Weapon:
  private var currentOwner: Option[Character] = initialOwner

  /** @inheritdoc */
  override def damage: Int = attackPoints

  /** @inheritdoc */
  override def weight: Int = weaponWeight

  /** @inheritdoc */
  override def owner: Option[Character] = currentOwner

  /** @inheritdoc */
  override def magicDamageOption: Option[Int] = None

  /** @inheritdoc */
  override private[model] def clearOwner(): Unit =
    currentOwner = None

  /** Equips this weapon onto the given character and updates ownership.
   *
   * @param character The character equipping this weapon.
   */
  protected def assignTo(character: Character): Unit =
    character.equipWeapon(this)
    currentOwner = Some(character)
