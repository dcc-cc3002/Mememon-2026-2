package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Represents a sword weapon used by physical characters.
  *
  * @param weaponName the display name of the sword
  * @param attackPoints the sword's physical attack value
  * @param weaponWeight the sword's weight for action-bar calculations
  * @param owner the character that owns this sword
  */
class Sword(weaponName: String, attackPoints: Int, weaponWeight: Int, owner: Character)
    extends AbstractWeapon(weaponName, attackPoints, weaponWeight, owner):
  /** Returns the category used to validate which characters may equip this weapon.
    *
    * @return the sword weapon category
    */
  override val kind: WeaponKind = WeaponKind.Sword
