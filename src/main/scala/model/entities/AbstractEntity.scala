package cl.uchile.dcc
package model.entities

import model.actions.Action
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.*
import model.interactions.Target
import model.items.weapons.MagicWeapon
import model.map.Panel
import model.patronObserver.BaseSubject
import model.entities.characters.Character

import scala.collection.mutable.ListBuffer


/** Base abstract implementation for all combatant entities in the game.
 *
 * Encapsulates shared state (HP, defense, weight, action bar, map position) and default
 * double-dispatch target handling.
 *
 * @constructor Creates a new entity with the given base stats.
 * @param unitName The display name of the unit.
 * @param initialHp The initial and maximum health points.
 * @param initialDefense The initial defense points.
 * @param initialWeight The base weight of the unit.
 */
abstract class AbstractEntity(
                               unitName: String,
                               initialHp: Int,
                               initialDefense: Int,
                               initialWeight: Int
                             ) extends Entity
  with BaseSubject[Entity]:
  private var _hp: Int = math.max(0, initialHp)
  private val _maxHp: Int = math.max(0, initialHp)
  private var _defense: Int = initialDefense
  private val _weight: Int = initialWeight
  private var actionBar: Double = 0.0
  private var position: Option[Panel] = None
  private val actions: ListBuffer[String] = ListBuffer("Move", "Attack")

  /** @inheritdoc */
  override def name: String = unitName

  /** @inheritdoc */
  override def hp: Int = _hp

  /** @inheritdoc */
  override def maxHp: Int = _maxHp

  /** @inheritdoc */
  override def defense: Int = _defense

  /** @inheritdoc */
  override def weight: Int = _weight

  /** @inheritdoc */
  override def maxActionBar: Double = _weight.toDouble

  /** @inheritdoc */
  override def currentActionBar: Double = actionBar

  /** @inheritdoc */
  override def currentPosition: Option[Panel] = position

  /** @inheritdoc */
  override private[model] def setPosition(panel: Option[Panel]): Unit =
    position = panel

  /** @inheritdoc */
  override def availableActions: List[String] = actions.toList

  /** Registers an additional action name available to this unit.
   *
   * @param actionName The name of the action to register.
   */
  protected def registerAction(actionName: String): Unit =
    if !actions.contains(actionName) then actions += actionName

  /** @inheritdoc */
  override def addBar(value: Double): Unit =
    if value > 0 then actionBar += value

  /** @inheritdoc */
  override def resetBar(): Unit =
    actionBar = 0.0

  /** Verifies that this unit is alive before performing or receiving an action.
   *
   * @throws DeadUnitException if this unit's HP is zero or less.
   */
  protected def ensureAlive(): Unit =
    if _hp <= 0 then throw new DeadUnitException(s"$name is dead")

  /** Reduces current HP by the specified amount (clamped at 0) and notifies observers upon defeat.
   *
   * @param amount The positive amount of damage to subtract from HP.
   */
  protected def takeDamage(amount: Int): Unit =
    val effectiveDamage = math.max(amount, 0)
    _hp = math.max(_hp - effectiveDamage, 0)
    if _hp == 0 then notifyObservers(this)

  /** Restores current HP by the specified amount without exceeding `maxHp`.
   *
   * @param amount The amount of HP to restore.
   */
  protected def restoreHp(amount: Int): Unit =
    val effectiveHeal = math.max(amount, 0)
    _hp = math.min(_maxHp, _hp + effectiveHeal)

  /** Multiplies current defense by the given factor.
   *
   * @param factor The multiplicative factor applied to defense.
   */
  protected def scaleDefense(factor: Double): Unit =
    _defense = (_defense * factor).toInt

  /** @inheritdoc */
  override final def doAction(action: Action, target: Target): Unit =
    ensureAlive()
    dispatchAction(action, target)

  /** Dispatches the given action according to the concrete runtime class of this entity.
   *
   * @param action The action to execute.
   * @param target The target receiving the action.
   */
  protected def dispatchAction(action: Action, target: Target): Unit

  /** Applies damage from a character's equipped weapon to this entity.
   *
   * @param source The attacking character.
   * @throws DeadUnitException if this entity is already defeated.
   * @throws WeaponUnequipped if the attacking character has no weapon equipped.
   */
  protected def receiveWeaponDamage(source: Character): Unit =
    ensureAlive()
    source.weaponSlot match
      case Some(weapon) =>
        takeDamage(weapon.damage - _defense)
      case None =>
        throw new WeaponUnequipped(s"${source.name} cannot attack without a weapon")

  /** @inheritdoc */
  override def receiveDamageFromKnight(source: Knight): Unit = receiveWeaponDamage(source)

  /** @inheritdoc */
  override def receiveDamageFromThief(source: Thief): Unit = receiveWeaponDamage(source)

  /** @inheritdoc */
  override def receiveDamageFromArcher(source: Archer): Unit = receiveWeaponDamage(source)

  /** @inheritdoc */
  override def receiveDamageFromWhiteWizard(source: WhiteWizard): Unit = receiveWeaponDamage(source)

  /** @inheritdoc */
  override def receiveDamageFromBlackWizard(source: BlackWizard): Unit = receiveWeaponDamage(source)

  /** @inheritdoc */
  override def receiveDamageFromEnemy(source: Enemy): Unit =
    ensureAlive()
    takeDamage(source.attackPoints - _defense)

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit =
    throw new InvalidInput(s"$name cannot be equipped as a weapon")

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit =
    throw new InvalidInput(s"$name cannot be equipped as a weapon")

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit =
    throw new InvalidInput(s"$name cannot be equipped as a weapon")

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"$name cannot be equipped as a weapon")

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"$name cannot be equipped as a weapon")

  /** @inheritdoc */
  override def usePotionOnArcher(source: Archer): Unit =
    throw new InvalidInput(s"$name cannot be consumed as a potion")

  /** @inheritdoc */
  override def usePotionOnThief(source: Thief): Unit =
    throw new InvalidInput(s"$name cannot be consumed as a potion")

  /** @inheritdoc */
  override def usePotionOnKnight(source: Knight): Unit =
    throw new InvalidInput(s"$name cannot be consumed as a potion")

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"$name cannot be consumed as a potion")

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"$name cannot be consumed as a potion")

  /** @inheritdoc */
  override def receiveHeal(source: WhiteWizard): Unit =
    throw new InvalidSpell(s"$name cannot receive Heal")

  /** @inheritdoc */
  override def receivePurification(source: WhiteWizard): Unit =
    throw new InvalidSpell(s"$name cannot receive Purification")

  /** @inheritdoc */
  override def receiveMeteorite(source: BlackWizard): Unit =
    throw new InvalidSpell(s"$name cannot receive Meteorite")

  /** @inheritdoc */
  override def receiveThunder(source: BlackWizard): Unit =
    ensureAlive()
    source.castSpell(20) { (magicDamage, multiplier) =>
      val totalDamage = (magicDamage * multiplier).toInt
      takeDamage(totalDamage)
    }

  /** @inheritdoc */
  override def executeMovement(source: BlackWizard): Unit =
    throw new InvalidPanelToMove(s"$name is not a valid panel to move into")

  /** @inheritdoc */
  override def executeMovement(source: WhiteWizard): Unit =
    throw new InvalidPanelToMove(s"$name is not a valid panel to move into")

  /** @inheritdoc */
  override def executeMovement(source: Archer): Unit =
    throw new InvalidPanelToMove(s"$name is not a valid panel to move into")

  /** @inheritdoc */
  override def executeMovement(source: Thief): Unit =
    throw new InvalidPanelToMove(s"$name is not a valid panel to move into")

  /** @inheritdoc */
  override def executeMovement(source: Knight): Unit =
    throw new InvalidPanelToMove(s"$name is not a valid panel to move into")

  /** @inheritdoc */
  override def executeMovement(source: Enemy): Unit =
    throw new InvalidPanelToMove(s"$name is not a valid panel to move into")

  /** @inheritdoc */
  override def unequipWeapon(): Unit =
    throw new InvalidInput(s"$name does not have an equipment slot")

  /** @inheritdoc */
  override def receiveDamageFromMeteorite(value: Int): Unit =
    if _hp > 0 then takeDamage(value)
