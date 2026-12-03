package cl.uchile.dcc

import model.turnScheduler.TurnScheduler

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.exceptions.{DeadUnitException, InvalidInput}
import cl.uchile.dcc.model.factory.{EntityFactory, ItemFactory}
import cl.uchile.dcc.model.factory.entityTypeFactory.{ArcherFactory, BlackWizardFactory, EnemyFactory, KnightFactory, ThiefFactory, WhiteWizardFactory}
import cl.uchile.dcc.model.factory.potionFactory.{HealingFactory, MagicStrengthFactory, RestoreManaFactory, StrengthFactory}
import cl.uchile.dcc.model.factory.weaponFactory.{BowFactory, DaggerFactory, StaffFactory, SwordFactory, WandFactory}
import cl.uchile.dcc.model.interactions.{Source, Target}
import cl.uchile.dcc.model.items.weapons.weaponType.Dagger
import cl.uchile.dcc.model.map.PanelMap
import cl.uchile.dcc.model.patronObserver.{Observer, Subject}
import cl.uchile.dcc.model.player.Player
import cl.uchile.dcc.model.entities.characters.Character

import scala.collection.mutable.ListBuffer
import scala.util.Random

/** Central controller coordinating the game flow, turn scheduling, actions, factories, and game-over state.
 *
 * Connects the model entities with external callers without allowing model classes to depend on
 * the controller. Observes players to detect when a faction is defeated.
 *
 * @constructor Creates a new GameController with an empty scheduler and active game state.
 */
class GameController extends Observer[String]:
  private var scheduler: TurnScheduler = new TurnScheduler
  private var currentUnit: Option[Entity] = None
  private var nextUnit: Option[Entity] = None
  private var firstPlayer: Option[Player] = None
  private var secondPlayer: Option[Player] = None
  private var map: Option[PanelMap] = None
  private var gameOver: Boolean = false
  private var endGameMessage: Option[String] = None
  private var lastErrorMessage: Option[String] = None

  /** Returns the entity currently playing its turn, if any.
   *
   * @return `Some(entity)` for the active unit, or `None` if no turn has started.
   */
  def currentEntity: Option[Entity] = currentUnit

  /** Returns the entity scheduled to play the upcoming turn, if determined.
   *
   * @return `Some(entity)` for the upcoming unit, or `None`.
   */
  def nextEntity: Option[Entity] = nextUnit

  /** Returns the first player initialized or registered in the game.
   *
   * @return `Some(player)` if initialized, or `None`.
   */
  def player1: Option[Player] = firstPlayer

  /** Returns the second player initialized or registered in the game.
   *
   * @return `Some(player)` if initialized, or `None`.
   */
  def player2: Option[Player] = secondPlayer

  /** Returns the battlefield map initialized for the game, if any.
   *
   * @return `Some(panelMap)` if initialized, or `None`.
   */
  def gameMap: Option[PanelMap] = map

  /** Indicates whether the game has ended due to the defeat of one player's team.
   *
   * @return `true` if the game is over, `false` otherwise.
   */
  def isGameOver: Boolean = gameOver

  /** Returns the game-over notification message emitted when a team was defeated, if any.
   *
   * @return `Some(message)` once the game ends, or `None` while ongoing.
   */
  def gameOverMessage: Option[String] = endGameMessage

  /** Returns the error message from the most recently failed action execution, if any.
   *
   * @return `Some(errorMessage)` if the last action failed, or `None` if it succeeded.
   */
  def lastError: Option[String] = lastErrorMessage

  /** Registers a player with the controller and subscribes to their defeat notifications.
   *
   * @param player The player to register.
   * @param isFirstPlayer `true` to assign as player 1, `false` to assign as player 2.
   */
  def registerPlayer(player: Player, isFirstPlayer: Boolean = true): Unit =
    player.attach(this)
    if isFirstPlayer then firstPlayer = Some(player)
    else secondPlayer = Some(player)
    for entity <- player.entitiesList do addEntity(entity)

  /** Advances the turn cycle by incrementing action bars until at least one living unit is ready.
   *
   * Resets the action bar of the unit that just finished acting, promotes `nextEntity` to
   * `currentEntity`, and computes the next unit to act. Does nothing if the game is already over
   * or if there are no living entities in the scheduler.
   *
   * @param gameVelocity The positive action bar increment applied per tick.
   */
  def getNextTurn(gameVelocity: Int): Unit =
    if !gameOver && gameVelocity > 0 then
      currentUnit = nextUnit
      currentUnit.foreach(_.resetBar())
      val livingEntities = scheduler.entityList.filter(_.hp > 0)
      if livingEntities.nonEmpty then
        while scheduler.completedEntities().isEmpty do
          scheduler.addAllBars(gameVelocity)
        nextUnit = Some(scheduler.currentTurn)
      else
        nextUnit = None

  /** Adds a combat entity into the controller's turn scheduler.
   *
   * @param entity The unit to register.
   */
  def addEntity(entity: Entity): Unit =
    scheduler.addEntity(entity)

  /** Returns the list of action identifiers available to the given entity.
   *
   * @param entity The unit to inspect.
   * @return An immutable list of available action names.
   */
  def availableActions(entity: Entity): List[String] =
    entity.availableActions

  /** Executes an action from a source onto a target, capturing and recording any domain exception.
   *
   * If the action succeeds, `lastError` is cleared (`None`). If the action fails by throwing an
   * exception, the error message is stored in `lastError` without crashing the controller,
   * preserving the current unit's turn as required by the specification.
   *
   * @param action The action to execute.
   * @param source The unit initiating the action.
   * @param target The target receiving the action.
   * @return `true` if the action succeeded, `false` if an exception occurred.
   */
  def executeAction(action: Action, source: Source, target: Target): Boolean =
    try
      source.doAction(action, target)
      lastErrorMessage = None
      true
    catch
      case e: Exception =>
        lastErrorMessage = Some(e.getMessage)
        println(e.getMessage)
        false

  /** Resets the controller to a clean initial state, clearing entities, players, map, and flags. */
  def resetGame(): Unit =
    scheduler.entityList.foreach(_.resetBar())
    scheduler = new TurnScheduler
    currentUnit = None
    nextUnit = None
    firstPlayer = None
    secondPlayer = None
    map = None
    gameOver = false
    endGameMessage = None
    lastErrorMessage = None

  /** @inheritdoc */
  override def update(subject: Subject[String], response: String): Unit =
    gameOver = true
    endGameMessage = Some(response)
    println(response)

  /** Initializes a complete randomized match using entity, weapon, and potion factories.
   *
   * Creates a battlefield [[PanelMap]], instantiates two [[Player]] factions, generates random
   * rosters of units and resources (weapons and potions) for each side using the factory pattern,
   * assigns items to characters' inventories, registers units in the turn scheduler, and places
   * all units onto map panels.
   *
   * @param mapWidth The width of the generated battlefield grid (defaults to 5).
   * @param mapHeight The height of the generated battlefield grid (defaults to 5).
   * @param random The random generator used to sample units and items.
   */
  def init(mapWidth: Int = 5, mapHeight: Int = 5, random: Random = new Random()): Unit =
    resetGame()
    val battlefield = new PanelMap(mapWidth, mapHeight)
    map = Some(battlefield)

    val entityFactories: Vector[EntityFactory] = Vector(
      new ArcherFactory,
      new BlackWizardFactory,
      new EnemyFactory,
      new KnightFactory,
      new ThiefFactory,
      new WhiteWizardFactory
    )

    val itemFactories: Vector[ItemFactory] = Vector(
      new HealingFactory,
      new MagicStrengthFactory,
      new RestoreManaFactory,
      new StrengthFactory,
      new BowFactory,
      new DaggerFactory,
      new StaffFactory,
      new SwordFactory,
      new WandFactory
    )

    val p1 = new Player("Player 1")
    val p2 = new Player("Player 2")
    registerPlayer(p1, isFirstPlayer = true)
    registerPlayer(p2, isFirstPlayer = false)

    populatePlayer(p1, rowY = 0, battlefield, entityFactories, itemFactories, random)
    populatePlayer(p2, rowY = math.max(0, mapHeight - 1), battlefield, entityFactories, itemFactories, random)

  private def populatePlayer(
                              player: Player,
                              rowY: Int,
                              battlefield: PanelMap,
                              entityFactories: Vector[EntityFactory],
                              itemFactories: Vector[ItemFactory],
                              random: Random
                            ): Unit =
    val entitiesCount = random.between(1, 6)
    val itemsCount = random.between(1, 8)
    val spawnedCharacters = scala.collection.mutable.ListBuffer.empty[Character]

    for i <- 0 until entitiesCount do
      val factory = entityFactories(random.nextInt(entityFactories.length))
      val entity = factory.make()
      player.summon(entity)
      addEntity(entity)
      val colX = i % battlefield.maxX
      battlefield.placeEntity(entity, colX, rowY)
      entity match
        case c: Character => spawnedCharacters += c
        case _ => ()

    for _ <- 0 until itemsCount do
      val factory = itemFactories(random.nextInt(itemFactories.length))
      val item = factory.make()
      player.addItem(item)
      if spawnedCharacters.nonEmpty then
        val recipient = spawnedCharacters(random.nextInt(spawnedCharacters.length))
        recipient.addToInventory(item)
