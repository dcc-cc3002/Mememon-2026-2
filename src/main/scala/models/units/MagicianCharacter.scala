package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Public contract for characters that can cast spells. */
trait MagicianCharacter extends Character:
  /** Current mana. */
  def mana: Int
  /** Updates current mana.
    *
    * @param value the new mana value
    */
  def mana_=(value: Int): Unit
  /** Maximum mana. */
  def maxMana: Int
  /** One-use multiplier applied to the next successful spell. */
  def magicDamageMultiplier: Double
  /** Updates the pending one-use spell multiplier.
    *
    * @param value the multiplier for the next successful spell
    */
  def magicDamageMultiplier_=(value: Double): Unit
  /** Checks whether this mage can cast the spell's school.
    * @param action the spell to check
    * @return `true` if the spell belongs to this mage's school
    */
  def canCast(action: Spell): Boolean
