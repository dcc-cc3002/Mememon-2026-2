package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Shared mana, weapon and school validation for spells.
  *
  * @param cost the mana required to cast this spell
  * @param school the school of magic this spell belongs to
  */
abstract class SpellAction(val cost: Int, val school: SpellSchool) extends Action with Spell:
  /** Calculates weapon magic damage with the active potion multiplier.
    *
    * @param mage the mage casting the spell
    * @return the effective magic damage from the mage's equipped weapon
    */
  def magicDamage(mage: MagicianCharacter): Int =
    math.round(mage.equippedWeapon.fold(0.0)(_.magicPoints * mage.magicDamageMultiplier)).toInt
  /** Calculates healing as 20% of max HP plus one quarter of magic damage.
    *
    * @param mage the mage casting the healing spell
    * @return the number of hit points to restore
    */
  def healAmount(mage: MagicianCharacter): Int = math.round(mage.maxHp * 0.20 + magicDamage(mage) / 4.0).toInt
  /** Calculates purification as 15% of current HP plus half of magic damage.
    *
    * @param mage the mage casting the spell
    * @param targetHp the target's current hit points
    * @return the number of hit points to remove
    */
  def damage(mage: MagicianCharacter, targetHp: Int): Int = math.round(targetHp * 0.15 + magicDamage(mage) / 2.0).toInt

  /** Delegates spell casting to a character; only mage implementations accept it. */
  final override def executeByCharacter(source: Character, target: Target): Boolean = source.castSpell(this, target)
  /** Rejects spell casting by enemies. */
  override def executeByEnemy(source: Enemy, target: Target): Boolean = false
  /** Applies this spell's effect through target dispatch. */
  protected def applyTo(mage: MagicianCharacter, target: Target): Boolean

  /** Validates a mage, applies the spell and consumes mana only on success. */
  final def executeFromMage(mage: MagicianCharacter, target: Target): Boolean =
    require(mage.hp > 0, "A defeated unit cannot perform actions.")
    require(mage.canCast(this), "This mage cannot cast this spell school.")
    require(mage.mana >= cost, "There is not enough mana to cast this spell.")
    require(mage.equippedWeapon.exists(_.isMagical), "A magical weapon is required to cast spells.")
    val succeeded = applyTo(mage, target)
    if succeeded then
      mage.mana -= cost
      mage.magicDamageMultiplier = 1.0
    succeeded
