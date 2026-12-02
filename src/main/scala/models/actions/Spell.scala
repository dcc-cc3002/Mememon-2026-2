package cl.uchile.dcc.models.actions

import cl.uchile.dcc.models.units.MagicianCharacter

/** Public contract for spells that can be cast by a magical character. */
trait Spell:
  /** Mana required to cast the spell. */
  def cost: Int
  /** School the spell belongs to. */
  def school: SpellSchool
  /** Executes the spell after validating the mage and its resources.
    *
    * @param mage the character casting the spell
    * @param target the target receiving the spell
    * @return `true` when the target accepts the spell
    */
  def executeFromMage(mage: MagicianCharacter, target: Target): Boolean
