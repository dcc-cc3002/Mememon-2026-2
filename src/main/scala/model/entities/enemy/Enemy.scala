package cl.uchile.dcc
package model.entities.enemy

import model.entities.AbstractEntity

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard
import cl.uchile.dcc.model.exceptions.{DeadUnitException, InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}
import cl.uchile.dcc.model.interactions.Target
import cl.uchile.dcc.model.items.weapons.MagicWeapon

/** Represents an enemy unit with innate attack points that cannot equip weapons, use potions, or cast spells.
 *
 * @constructor Creates a new Enemy with attack, health, defense, and weight attributes.
 * @param initialAttack The innate physical attack points of the enemy.
 * @param initialHp The initial and maximum health points of the enemy.
 * @param initialDefense The initial defense points of the enemy.
 * @param initialWeight The base weight of the enemy.
 */
class Enemy(
             initialAttack: Int,
             initialHp: Int,
             initialDefense: Int,
             initialWeight: Int
           ) extends AbstractEntity("Enemy", initialHp, initialDefense, initialWeight):
  private val _attack: Int = initialAttack

  /** Returns the physical attack points of this enemy.
   *
   * @return The innate attack value.
   */
  def attackPoints: Int = _attack

  /** Alias for [[attackPoints]] returning the base damage dealt by this enemy.
   *
   * @return The innate attack value.
   */
  def damage: Int = attackPoints

  /** @inheritdoc */
  override protected def dispatchAction(action: Action, target: Target): Unit =
    action.executeFromEnemy(this, target)

  /** @inheritdoc */
  override def receivePurification(source: WhiteWizard): Unit =
    ensureAlive()
    source.castSpell(25) { (magicDamage, multiplier) =>
      val baseDamage = (hp * 15) / 100 + magicDamage / 2
      val totalDamage = (baseDamage * multiplier).toInt
      takeDamage(totalDamage)
    }

