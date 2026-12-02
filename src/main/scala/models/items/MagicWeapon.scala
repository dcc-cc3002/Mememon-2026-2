package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Weapon subtype that enables spell casting and carries magical power.
  * @param name the display name
  * @param attack the physical attack value
  * @param weight the weapon's weight
  * @param owner the character that owns the weapon
  * @param points the weapon's magical attack value
  */
abstract class MagicWeapon(name: String, attack: Int, weight: Int, owner: Character, points: Int)
    extends AbstractWeapon(name, attack, weight, owner):
  /** Magical attack points used to calculate spell effects. */
  override val magicPoints: Int = points
  /** Indicates that this weapon enables spell casting. */
  override def isMagical: Boolean = true
