package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*


/** Mage class allowed to use dark spells and magical weapons.
  * @param name the mage's display name
  * @param hp the mage's starting hit points
  * @param defense the mage's damage reduction
  * @param weight the mage's base action-bar capacity
  * @param mana the mage's starting and maximum mana
  */
class BlackMagician(name: String, hp: Int, defense: Int, weight: Int, mana: Int)
    extends AbsMagicianCharacter(name, hp, defense, weight, mana):
  /** Identifies this unit as a black magician. */
  override val role: UnitRole = UnitRole.BlackMagician
  /** Weapons this mage is allowed to equip. */
  override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Wand, WeaponKind.MagicStaff)
  /** Checks whether the spell belongs to the dark school. */
  override def canCast(action: Spell): Boolean = action.school == SpellSchool.Dark
