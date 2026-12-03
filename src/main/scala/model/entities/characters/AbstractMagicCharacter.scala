package cl.uchile.dcc
package model.entities.characters

import model.exceptions.{InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}

/** Base abstract class for magic characters managing mana and spell empowerment.
  *
  * @constructor Creates a new magic character with health, defense, weight, and mana attributes.
  * @param characterName The class/display name of the magic character.
  * @param initialHp The initial and maximum health points.
  * @param initialDefense The initial defense points.
  * @param initialWeight The base weight of the character.
  * @param initialMana The initial and maximum mana points.
  */
abstract class AbstractMagicCharacter(
    characterName: String,
    initialHp: Int,
    initialDefense: Int,
    initialWeight: Int,
    initialMana: Int
) extends AbstractCharacter(characterName, initialHp, initialDefense, initialWeight)
    with MagicCharacter:
  private var currentMana: Int = math.max(0, initialMana)
  private val _maxMana: Int = math.max(0, initialMana)
  private var _empoweredSpell: Boolean = false

  /** @inheritdoc */
  override def mana: Int = currentMana

  /** @inheritdoc */
  override def maxMana: Int = _maxMana

  /** @inheritdoc */
  override def empoweredSpell: Boolean = _empoweredSpell

  /** @inheritdoc */
  override private[model] def activateEmpowerment(): Unit =
    _empoweredSpell = true

  /** @inheritdoc */
  override def restoreManaByPotion(): Unit =
    ensureAlive()
    currentMana = math.min(currentMana + (0.3 * _maxMana).toInt, _maxMana)

  /** @inheritdoc */
  override def discountMana(value: Int): Unit =
    if value > 0 then currentMana = math.max(0, currentMana - value)

  /** @inheritdoc */
  override def castSpell(manaCost: Int)(effect: (Int, Double) => Unit): Unit =
    ensureAlive()
    weaponSlot match
      case None =>
        throw new WeaponUnequipped(s"$name cannot cast a spell without a weapon")
      case Some(weapon) =>
        weapon.magicDamageOption match
          case None =>
            throw new InvalidWeaponToSpell(s"$name cannot cast a spell with ${weapon.name}")
          case Some(magicDmg) =>
            if currentMana < manaCost then
              throw new NotEnoughMana(s"$currentMana mana is not enough to cast spell requiring $manaCost")
            val multiplier = if _empoweredSpell then 1.5 else 1.0
            effect(magicDmg, multiplier)
            _empoweredSpell = false
            discountMana(manaCost)
