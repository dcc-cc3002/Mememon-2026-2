package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Represents a bow weapon used by archers.
  *
  * @param weaponName the display name of the bow
  * @param attackPoints the bow's physical attack value
  * @param weaponWeight the bow's weight for action-bar calculations
  * @param owner the character that owns this bow
  */
class Bow(weaponName: String, attackPoints: Int, weaponWeight: Int, owner: Character)
    extends AbstractWeapon(weaponName, attackPoints, weaponWeight, owner):
  /** Returns the category used to validate which characters may equip this weapon.
    *
    * @return the bow weapon category
    */
  override val kind: WeaponKind = WeaponKind.Bow
