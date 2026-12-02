package cl.uchile.dcc.models.factories

import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.units.Character

/** Creates weapons and potions for character creation. */
trait WeaponPotionFactory:
  /** Creates a random weapon accepted by and owned by the supplied character.
    * @param owner character that will own the weapon
    * @return a compatible weapon
    */
  def createWeapon(owner: Character): Weapon

  /** Creates a random potion usable by the supplied character.
    * @param character intended potion user
    * @return a newly created potion
    */
  def createPotion(character: Character): Potion
