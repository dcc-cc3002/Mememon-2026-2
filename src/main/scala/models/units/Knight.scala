package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*


/** Character class that can equip swords.
  *
  * @param name the character's name
  * @param hp the character's initial hit points
  * @param defense the character's damage reduction
  * @param weight the character's base action-bar capacity
  */
class Knight(name: String, hp: Int, defense: Int, weight: Int) extends AbsCharacter(name, hp, defense, weight):
  /** Identifies this unit as a knight. */
  override val role: UnitRole = UnitRole.Knight
  /** Weapons this character is allowed to equip. */
  override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Sword)
