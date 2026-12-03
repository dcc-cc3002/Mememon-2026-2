package cl.uchile.dcc
package model.units

import model.actions.{ActionContract, Attack, Move, Source, Target}
import model.exceptions.InvalidActionException
import model.observers.BaseSubject

/** Base class that stores the properties shared by all units.
 *
 * By default, a unit can attack, move, and receive attacks and Thunder.
 * Every other action fails, unless a subclass allows it.
 * When the unit is defeated, it notifies its observers.
 *
 * @param name The name of the unit.
 * @param maxHealth The maximum health points of the unit. The unit starts with this health.
 * @param initialDefense The defense points the unit starts with.
 * @param weight The weight of the unit.
 */
abstract class AbstractUnit(val name: String, val maxHealth: Int, val initialDefense: Int, val weight: Int) extends BaseSubject[UnitsCommon] with UnitsCommon {
  private var currentHealth: Int = maxHealth
  private var currentDefense: Int = initialDefense

  override def health: Int = currentHealth
  override def defense: Int = currentDefense

  override def takeDamage(amount: Int): Unit = {
    var damage = amount
    if (amount < 0) {
      damage = 0
    }
    val wasAlive = currentHealth > 0
    val newHealth = currentHealth - damage
    if (newHealth < 0) {
      currentHealth = 0
    }
    else {
      currentHealth = newHealth
    }
    // Notification occurs only once, exactly when the unit is defeated.
    if (wasAlive && currentHealth == 0) {
      notifyObservers(this)
    }
  }

  /** Restores health points, without going above the maximum health.
   *
   * @param amount The health points to restore. Negative amounts are ignored.
   */
  protected def restoreHealth(amount: Int): Unit = {
    var healing = amount
    if (amount < 0) {
      healing = 0
    }
    val newHealth = currentHealth + healing
    if (newHealth > maxHealth) {
      currentHealth = maxHealth
    }
    else {
      currentHealth = newHealth
    }
  }

  /** Changes the defense points of the unit.
   *
   * @param newDefense The new defense points.
   */
  protected def changeDefense(newDefense: Int): Unit =
    currentDefense = newDefense

  
  override def actions: List[ActionContract] =
    List(new Attack("Attack"), new Move("Move"))


  /** Checks that the unit is not defeated before it receives an action.
   *
   * @param actionName The name of the action, used in the error message.
   * @throws InvalidActionException if the unit has no health points.
   */
  protected def checkNotDefeated(actionName: String): Unit = {
    if (health <= 0) {
      throw new InvalidActionException(s"$name cannot receive $actionName because it is defeated")
    }
  }


  // Source, entry point of the action system
  override def doAction(action: ActionContract, target: Target): Boolean = {
    if (health <= 0) {
      throw new InvalidActionException(s"$name is unable to perform ${action.name} since it has no health points")
    }
    action.execute(this, target)
  }

  override def attackTo(target: Target): Boolean =
    target.receivesAttack(this)

  override def moveTo(target: Target): Boolean =
    target.receivesMove(this)

  // Source, actions that fail unless a subclass allows
  override def equipWeaponTo(target: Target): Boolean = false
  override def consumePotionTo(target: Target): Boolean = false
  override def thunderTo(target: Target): Boolean = false
  override def meteorTo(target: Target): Boolean = false
  override def healTo(target: Target): Boolean = false
  override def purifyTo(target: Target): Boolean = false


  // Target, actions every unit can receive
  override def receivesAttack(source: Source): Boolean = {
    checkNotDefeated("Attack")
    takeDamage(source.attackDamage - defense)
    true
  }

  override def receivesThunder(source: Source): Boolean = {
    checkNotDefeated("Thunder")
    takeDamage(source.magicDamage)
    true
  }

  // Target, actions that fail unless a subclass allows
  override def receivesMove(unit: UnitsCommon): Boolean = false
  override def receivesMeteor(source: Source): Boolean = false
  override def receivesEquipWeapon(character: Character): Boolean = false
  override def receivesConsumePotion(character: Character): Boolean = false

  override def receivesPurify(source: Source): Boolean = {
    throw new InvalidActionException(s"Purify cannot be applied to $name. This effect is restricted to enemy targets.")
  }

  override def receivesHeal(source: Source): Boolean = {
    throw new InvalidActionException(s"$name cannot be healed. This power only works on characters.")
  }

}

