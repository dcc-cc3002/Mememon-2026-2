package cl.uchile.dcc
package model.entities.characters


/** Represents a magic-capable character with a mana pool and spell empowerment state. */
trait MagicCharacter extends Character:

  /** Returns the current mana points of this magic character.
   *
   * @return Current mana points.
   */
  def mana: Int

  /** Returns the maximum mana points of this magic character.
   *
   * @return Maximum mana points.
   */
  def maxMana: Int

  /** Indicates whether the next spell cast by this character is empowered (+50% potency).
   *
   * @return `true` if empowered, `false` otherwise.
   */
  def empoweredSpell: Boolean

  /** Activates spell empowerment from a MagicStrength potion. */
  private[model] def activateEmpowerment(): Unit

  /** Restores 30% of maximum mana points from a RestoreMana potion. */
  def restoreManaByPotion(): Unit

  /** Consumes a specific amount of mana points.
   *
   * @param value The mana cost to deduct.
   */
  def discountMana(value: Int): Unit

  /** Validates spell prerequisites (equipped magic weapon and sufficient mana), runs the
   * spell effect with base magic damage and empowerment multiplier, and consumes mana/empowerment
   * only if the spell succeeds.
   *
   * @param manaCost The mana required to cast the spell.
   * @param effect A function taking `(baseMagicDamage, multiplier)` and applying the spell effect.
   */
  def castSpell(manaCost: Int)(effect: (Int, Double) => Unit): Unit
