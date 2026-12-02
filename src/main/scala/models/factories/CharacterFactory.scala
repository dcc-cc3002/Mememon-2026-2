package cl.uchile.dcc.models.factories

import cl.uchile.dcc.models.units.Character

/** Creates playable characters with their starting equipment and consumables. */
trait CharacterFactory:
  /** Creates a random character and assigns its initial resources.
    * @return a playable character with a compatible equipped weapon and potions
    */
  def createCharacter(): Character
