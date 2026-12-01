package cl.uchile.dcc.controller

import cl.uchile.dcc.battle.TurnScheduler
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.factories.*
/** Coordinates battle creation, turns and action execution.
  *
  * @param characterFactory factory used to build the playable side
  * @param enemyFactory factory used to build the opposing side
  */
class GameController(
    private val characterFactory: CharacterFactory = new RandomCharacterFactory(),
    private val enemyFactory: EnemyFactory = new RandomEnemyFactory()
) extends PlayerObserver {
  
  // Instantiate the TurnScheduler
  private val scheduler = new TurnScheduler()

  // Store an Entity to perfectly match the scheduler's type.
  // Using Option because at the start (or after a reset) no one is playing.
  private var currentUnit: Option[Entity] = None
  private var teams: Option[(Player, Player)] = None
  private var gameOverMessage: Option[String] = None

  /** Returns the unit currently scheduled to act.
    *
    * @return the acting unit, or `None` when no unit can act
    */
  def getCurrentUnit: Option[Entity] = currentUnit

  /** Returns the final message after a team is defeated.
    *
    * @return the game-over message, or `None` while the game is active
    */
  def getGameOverMessage: Option[String] = gameOverMessage

  /** Registers the two groups participating in the battle and observes their defeat.
    *
    * Their units are also added to the turn scheduler.
    *
    * @param first the first player's group
    * @param second the opposing player's group
    */
  def setPlayers(first: Player, second: Player): Unit =
    require(first ne second, "A battle requires two different player groups.")
    teams.foreach { case (oldFirst, oldSecond) =>
      oldFirst.removeObserver(this)
      oldSecond.removeObserver(this)
    }
    scheduler.reset()
    currentUnit = None
    gameOverMessage = None
    teams = Some((first, second))
    (first.playerUnits ++ second.playerUnits).distinct.foreach(scheduler.addUnit)
    first.addObserver(this)
    second.addObserver(this)

  /** Creates two randomized groups, registers them, and starts the first turn.
    * The first group contains playable characters with weapons and potions; the
    * opposing group contains enemies. The factories are constructor dependencies,
    * so callers can provide deterministic implementations for tests.
    *
    * @param unitsPerTeam number of units to create for each group
    * @return the created player group and enemy group
    */
  def initializeRandomGame(unitsPerTeam: Int = 3): (Player, Player) =
    require(unitsPerTeam > 0, "Each team must contain at least one unit.")
    val playerTeam = new Player(List.fill(unitsPerTeam)(characterFactory.createCharacter()))
    val enemyTeam = new Player(List.fill(unitsPerTeam)(enemyFactory.createEnemy()))
    setPlayers(playerTeam, enemyTeam)
    nextTurn()
    (playerTeam, enemyTeam)

  /** Advances action bars until a living unit is ready, then starts its turn.
    */
  def nextTurn(): Unit =
    if gameOverMessage.isDefined then currentUnit = None
    else
      var next = scheduler.getNextUnit
      while next.isEmpty && scheduler.hasLivingUnits do
        scheduler.increaseActionBars(1.0)
        next = scheduler.getNextUnit
      currentUnit = next
      currentUnit.foreach(scheduler.resetActionBar)

  /** Returns the actions exposed by an entity that can act.
    *
    * @param unit the entity whose actions are requested
    * @return the entity's available actions
    */
  def getAvailableActions(unit: Entity): List[Action] =
    unit.availableActions

  /** Executes an available action for the current unit and advances on success.
    *
    * @param actionId the identifier of the action to execute
    * @param target the target that receives the action
    * @return the action result or game-over message, or `None` if no action was selected
    */
  def executeAction(actionId: String, target: Target): Option[String] =
    gameOverMessage.orElse {
      currentUnit.flatMap { source =>
        source.getAction(actionId).map { action =>
          val success = source.doAction(action, target)
          if success then
            if gameOverMessage.isEmpty then nextTurn()
            gameOverMessage.getOrElse(s"Action '${action.name}' executed successfully.")
          else s"Action '${action.name}' failed."
        }
      }
    }

  /** Receives the defeat event and records a distinct game-over message.
    *
    * @param player the defeated player group
    */
  override def onPlayerDefeated(player: Player): Unit =
    if gameOverMessage.isEmpty then
      teams.foreach { case (first, second) =>
        if first.isDefeated && second.isDefeated then gameOverMessage = Some("Game finished: draw.")
        else if player eq first then gameOverMessage = Some("Game finished: Player 2 wins.")
        else if player eq second then gameOverMessage = Some("Game finished: Player 1 wins.")
      }
      if gameOverMessage.isDefined then currentUnit = None

  /** Clears the current turn and all scheduler state. */
  def resetGame(): Unit =
    teams.foreach { case (first, second) =>
      first.removeObserver(this)
      second.removeObserver(this)
    }
    teams = None
    currentUnit = None
    gameOverMessage = None
    scheduler.reset()
  /** Adds a battle unit to the turn scheduler.
    *
    * @param unit the entity to include in turn scheduling
    */
  def addUnit(unit: Entity): Unit = scheduler.addUnit(unit)
}
