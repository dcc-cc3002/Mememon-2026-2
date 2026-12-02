package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Wand weapon for mages.
  * @param weaponName the display name
  * @param attackPoints the physical attack value
  * @param weaponWeight the weight used for action-bar calculations
  * @param owner the character that owns the wand
  * @param magicPoints the wand's magical attack value
  */
class Wand(weaponName: String, attackPoints: Int, weaponWeight: Int, owner: Character, magicPoints: Int)
    extends MagicWeapon(weaponName, attackPoints, weaponWeight, owner, magicPoints):
  /** Returns the wand category. */
  override val kind: WeaponKind = WeaponKind.Wand
