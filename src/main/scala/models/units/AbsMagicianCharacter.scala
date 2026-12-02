package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Adds mana and spell-school validation to a character.
  *
  * @param name the mage's display name
  * @param hp the mage's starting hit points
  * @param defense the mage's damage reduction
  * @param weight the mage's base action-bar capacity
  * @param mana the mage's starting and maximum mana
  */
abstract class AbsMagicianCharacter(name: String, hp: Int, defense: Int, weight: Int, var mana: Int)
    extends AbsCharacter(name, hp, defense, weight) with MagicianCharacter:
  /** Maximum mana set when this mage is constructed. */
  override val maxMana: Int = mana
  /** Exposes the mage's capacity through the Character contract. */
  override def maxManaValue: Int = maxMana
  /** Multiplier consumed by the next successful spell. */
  override var magicDamageMultiplier: Double = 1.0
  /** Checks whether this mage can cast a spell from its school. */
  override def canCast(action: Spell): Boolean
  /** Restores mana without exceeding the mage's maximum. */
  override def restoreMana(amount: Int): Unit = mana = math.min(maxMana, mana + amount)
  /** Mages can consume magical potions. */
  override def canUseMagic: Boolean = true
  /** Applies the 50% bonus to the next successful spell. */
  override def boostNextSpell(): Unit = magicDamageMultiplier = 1.5
  availableActions = availableActions ++ List(new HealAction(), new PurifyAction(), new ThunderAction(), new MeteoriteAction())
  /** Delegates validation and spell execution to the selected spell. */
  override def castSpell(action: Spell, target: Target): Boolean = action.executeFromMage(this, target)
