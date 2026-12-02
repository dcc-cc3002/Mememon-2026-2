package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Shared public properties of a weapon. */
trait Armament:
  /** Display name of the weapon. */
  def weaponName: String
  /** Physical attack points. */
  def attackPoints: Int
  /** Weight added to the character's action-bar limit. */
  def weaponWeight: Int
  /** Character that owns the weapon.
    * @return the current owner
    */
  var owner: Character

