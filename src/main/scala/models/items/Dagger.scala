package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Represents a dagger weapon used by thieves.
  *
  * @param weaponName the display name of the dagger
  * @param attackPoints the dagger's physical attack value
  * @param weaponWeight the dagger's weight for action-bar calculations
  * @param owner the character that owns this dagger
  */
class Dagger(weaponName: String, attackPoints: Int, weaponWeight: Int, owner: Character)
    extends AbstractWeapon(weaponName, attackPoints, weaponWeight, owner):
  /** Returns the category used to validate which characters may equip this weapon.
    *
    * @return the dagger weapon category
    */
  override val kind: WeaponKind = WeaponKind.Dagger
