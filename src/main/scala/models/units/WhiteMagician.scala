package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*


/** Mage class allowed to use light spells and magical weapons.
  * @param name the mage's display name
  * @param hp the mage's starting hit points
  * @param defense the mage's damage reduction
  * @param weight the mage's base action-bar capacity
  * @param mana the mage's starting and maximum mana
  */
class WhiteMagician(name: String, hp: Int, defense: Int, weight: Int, mana: Int)
    extends AbsMagicianCharacter(name, hp, defense, weight, mana):
  /** Identifies this unit as a white magician. */
  override val role: UnitRole = UnitRole.WhiteMagician
  /** Weapons this mage is allowed to equip. */
  override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Wand, WeaponKind.MagicStaff)
  /** Checks whether the spell belongs to the light school. */
  override def canCast(action: Spell): Boolean = action.school == SpellSchool.Light
