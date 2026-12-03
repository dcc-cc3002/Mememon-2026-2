package cl.uchile.dcc
package controller

import model.actions.{ActionContract, Target}
import model.combat.{TurnScheduler, TurnSchedulerContract}
import model.units.UnitsCommon
import model.exceptions.InvalidActionException
import model.observers.{Observer, Subject}
import model.players.PlayerContract
import model.factories.{PotionFactory, WeaponFactory, CharacterFactory}
import model.usable.{Potion, Weapon}
import model.units.Character

/** Main controller of the game.
 *
 * It keeps the units in combat and the turn scheduler, decides which unit plays
 * each turn, and executes the actions of that unit.
 * It observes the players of the game, so it is notified when all the units of one of
 * them are defeated. At that moment the game is over, and no unit gets the turn again.
 * It is the client of the weapon, potion and character factories: it creates weapons,
 * potions and characters only through them, without depending on the concrete classes.
 *
 */
class GameController extends Observer[PlayerContract] {
  /** The amount (k) added to every action bar on each step of the turn cycle. */
  private val actionBarIncrease: Int = 10
  private val scheduler: TurnSchedulerContract = new TurnScheduler
  private var activeUnit: Option[UnitsCommon] = None
  private var turns: Int = 0

  private var errorMessage: Option[String] = None
  private var endMessage: Option[String] = None

  /** Adds a unit to the combat, with its action bar in 0. Does nothing if it is already there.
   *
   * @param unit The unit to add.
   */
  def addUnit(unit: UnitsCommon): Unit =
    scheduler.add(unit)

  /** Adds a player to the game and its units to the combat.
   *
   * The player is subscribed to each of its units, so it is notified when one of them is defeated,
   * and the controller is subscribed to the player, so it is notified when the player is defeated.
   *
   * @param player The player to add.
   */
  def addPlayer(player: PlayerContract): Unit = {
    player.attach(this)
    for (unit <- player.units) {
      unit.attach(player)
      addUnit(unit)
    }
  }

  /** Removes a unit from the combat.
   *
   * @param unit The unit to remove.
   */
  def removeUnit(unit: UnitsCommon): Unit = {
    scheduler.remove(unit)
  }

  /** Returns the units in combat. */
  def units: List[UnitsCommon] =
    scheduler.unitsArrayBuffer.toList

  /** Returns the unit that is playing its turn, or None if no unit has the turn. */
  def currentUnit: Option[UnitsCommon] =
    activeUnit

  /** Returns the number of turns completed since the game started or was reset. */
  def turnCount: Int =
    turns

  /** Decides which unit plays the next turn.
   *
   * Increases the action bars of all units at the same time until at least one of them
   * completes its bar, and gives the turn to the unit with the highest excess.
   * If a unit already has the turn, it keeps it until it performs an action.
   *
   * @return The unit that plays the turn, or None if there are no units in combat or the game is over.
   */
  def nextTurn(): Option[UnitsCommon] = {
    if (activeUnit.isEmpty && units.nonEmpty && !isGameOver) {
      while (scheduler.currentTurn().isEmpty) {
        scheduler.increaseActionBars(actionBarIncrease)
      }
      activeUnit = scheduler.currentTurn()
    }
    activeUnit
  }

  /** Returns the actions a unit can perform.
   *
   * @param unit The unit whose actions are requested.
   */
  def availableActions(unit: UnitsCommon): List[ActionContract] =
    unit.actions

  /** Executes an action of the current unit on a target.
   *
   * If the action succeeds, the action bar of the unit is reset and the turn ends.
   * If it fails, the turn does not change. When the action fails because one of its
   * restrictions is not met, the error is caught, printed in the console and saved,
   * so it can be read with lastError.
   *
   * @param action The action to execute.
   * @param target The entity that receives the action.
   * @return True if the action was executed successfully, false otherwise.
   */
  def executeAction(action: ActionContract, target: Target): Boolean = {
    errorMessage = None
    try {
      if (activeUnit.isDefined && activeUnit.get.doAction(action, target)) {
        scheduler.reset(activeUnit.get)
        activeUnit = None
        turns += 1
        true
      }
      else {
        false
      }
    } catch {
      case e: InvalidActionException => println(e.getMessage)
        errorMessage = Some(e.getMessage)
        false
    }
  }

  /** Returns the message of the error of the last action executed, or None if it did not throw an error. */
  def lastError: Option[String] =
    errorMessage

  /** Returns true if all the units of one of the players were defeated. */
  def isGameOver: Boolean =
    endMessage.isDefined

  /** Returns the message that indicates the end of the game, or None if the game is not over. */
  def gameOverMessage: Option[String] =
    endMessage

  // Observer, one of the players was defeated, so the game ends
  override def update(subject: Subject[PlayerContract], response: PlayerContract): Unit = {
    val message = "The game is over: one of the players has run out of units"
    println(message)
    endMessage = Some(message)
  }

  /** Resets the state of the game: every action bar goes back to 0, no unit has the turn,
   * and the turn count goes back to 0. The units stay in combat.
   */
  def resetGame(): Unit = {
    for (unit <- units) {
      scheduler.reset(unit)
    }
    activeUnit = None
    turns = 0
  }

  /** Creates a new weapon using a factory.
   *
   * @param factory The factory that creates the weapon.
   * @return The new weapon, without an owner.
   */
  def createWeapon(factory: WeaponFactory): Weapon =
    factory.make()

  /** Creates a new potion using a factory.
   *
   * @param factory The factory that creates the potion.
   * @return The new potion.
   */
  def createPotion(factory: PotionFactory): Potion =
    factory.make()

  /** Creates a new character using a factory.
   *
   * @param factory The factory that creates the character.
   * @return The new character, without an equipped weapon.
   */
  def createCharacter(factory: CharacterFactory): Character =
    factory.make()
}