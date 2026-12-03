package cl.uchile.dcc
package controller

import model.actions.{ActionContract, Target}
import model.combat.{TurnScheduler, TurnSchedulerContract}
import model.units.UnitsCommon
import model.exceptions.InvalidActionException
import model.observers.{Observer, Subject}
import model.players.PlayerContract
import model.usable.{Potion, Weapon}
import model.units.Character
import model.players.Player
import model.factories.{ArcherFactory, BlackWizardFactory, BowFactory, CharacterFactory, DaggerFactory,  FortitudePotionFactory, HealingPotionFactory, KnightFactory, MagicCharacterFactory, MagicStrengthPotionFactory,
  ManaPotionFactory, PotionFactory, StaffFactory, SwordFactory, ThiefFactory, WandFactory, WeaponFactory,
  WhiteWizardFactory}

import scala.util.Random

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

  private var gamePlayers: List[PlayerContract] = Nil

  private val commonCharacterFactories: List[CharacterFactory] =
    List(new KnightFactory(), new ArcherFactory(), new ThiefFactory())
  private val magicCharacterFactories: List[MagicCharacterFactory] =
    List(new BlackWizardFactory(), new WhiteWizardFactory())
  private val characterFactories: List[CharacterFactory] = commonCharacterFactories ++ magicCharacterFactories
  private val weaponFactories: List[WeaponFactory] =
    List(new SwordFactory(), new DaggerFactory(), new BowFactory(), new WandFactory(), new StaffFactory())
  private val potionFactories: List[PotionFactory] =
    List(new HealingPotionFactory(), new FortitudePotionFactory(), new ManaPotionFactory(), new MagicStrengthPotionFactory())

  /** The range of the random maximum health of the characters created by initializeGame. */
  private val minHealth: Int = 80
  private val maxHealth: Int = 120
  /** The range of the random defense of the characters created by initializeGame. */
  private val minDefense: Int = 5
  private val maxDefense: Int = 20
  /** The range of the random maximum mana of the magic characters created by initializeGame. */
  private val minMana: Int = 50
  private val maxMana: Int = 100
  /** The maximum number of random potions of each character created by initializeGame. */
  private val maxPotions: Int = 2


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
    gamePlayers = gamePlayers ++ List(player)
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

  /** Initializes a game with two players, whose characters and resources are created at random
   * through the factories.
   *
   * Each character has a random class, a random maximum health, defense and mana (if it uses magic),
   * a new weapon of each type in its inventory, between 0 and 2 random potions, and one random
   * weapon of its inventory equipped among the ones its class can use.
   * The players are added to the game with addPlayer, so the controller is notified when one of them is defeated.
   *
   * @param charactersPerPlayer The number of characters of each player.
   * @param random              The source of the random values. A Random with a fixed seed always creates the same game.
   */
  def initializeGame(charactersPerPlayer: Int, random: Random = new Random()): Unit = {
    for (_ <- 1 to 2) {
      val characters = (1 to charactersPerPlayer).map(_ => createRandomCharacter(random)).toList
      addPlayer(new Player(characters))
    }
  }

  /** Creates a character of a random class, with random resources, using the factories.
   *
   * @param random The source of the random values.
   * @return The new character, with one of its weapons equipped.
   */
  private def createRandomCharacter(random: Random): Character = {
    val weapons = weaponFactories.map(factory => createWeapon(factory))
    val potions = (1 to random.nextInt(maxPotions + 1)).map(_ => createPotion(randomElement(potionFactories, random))).toList
    for (factory <- magicCharacterFactories) {
      factory.mana = randomBetween(minMana, maxMana, random)
    }
    val factory = randomElement(characterFactories, random)
    factory.health = randomBetween(minHealth, maxHealth, random)
    factory.defense = randomBetween(minDefense, maxDefense, random)
    factory.utilities = weapons ++ potions
    val character = createCharacter(factory)
    val usableWeapons = weapons.filter(weapon => weapon.isEquippableBy(character))
    character.equip(randomElement(usableWeapons, random))
    character
  }

  /** Returns a random number between min and max, both included. */
  private def randomBetween(min: Int, max: Int, random: Random): Int =
    min + random.nextInt(max - min + 1)

  /** Returns a random element of a list that is not empty. */
  private def randomElement[T](elements: List[T], random: Random): T =
    elements(random.nextInt(elements.size))
  /** Returns the players of the game, in the order they were added. */
  def players: List[PlayerContract] =
    gamePlayers

}