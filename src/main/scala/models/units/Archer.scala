package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*


/** Character class that can equip bows.
  *
  * @param name the character's name
  * @param hp the character's initial hit points
  * @param defense the character's damage reduction
  * @param weight the character's base action-bar capacity
  */
class Archer(name: String, hp: Int, defense: Int, weight: Int) extends AbsCharacter(name, hp, defense, weight):
  /** Identifies this unit as an archer. */
  override val role: UnitRole = UnitRole.Archer
  /** Weapons this character is allowed to equip. */
  override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Bow)
