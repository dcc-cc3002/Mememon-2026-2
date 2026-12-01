package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*


/** Character class that can equip daggers.
  *
  * @param name the character's name
  * @param hp the character's initial hit points
  * @param defense the character's damage reduction
  * @param weight the character's base action-bar capacity
  */
class Thief(name: String, hp: Int, defense: Int, weight: Int) extends AbsCharacter(name, hp, defense, weight):
  /** Identifies this unit as a thief. */
  override val role: UnitRole = UnitRole.Thief
  /** Weapon categories this thief may equip. */
  override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Dagger)
