package cl.uchile.dcc

import model.turnScheduler.TurnScheduler

import cl.uchile.dcc.model.actions.Action
import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.exceptions.{DeadUnitException, InvalidInput}
import cl.uchile.dcc.model.factory.EntityTypeFactory.{ArcherFactory, BlackWizardFactory, EnemyFactory, KnightFactory, ThiefFactory, WhiteWizardFactory}
import cl.uchile.dcc.model.factory.PotionFactory.{HealingFactory, MagicStrengthFactory, RestoreManaFactory, StrengthFactory}
import cl.uchile.dcc.model.factory.WeaponFactory.{BowFactory, DaggerFactory, StaffFactory, SwordFactory, WandFactory}
import cl.uchile.dcc.model.interactions.{Source, Target}
import cl.uchile.dcc.model.items.weapons.weaponType.Dagger
import cl.uchile.dcc.model.patronObserver.{Observer, Subject}
import cl.uchile.dcc.model.player.Player

import scala.collection.mutable.ListBuffer
import scala.util.Random

class GameController extends Observer[String]:
  private var scheduler: TurnScheduler = new TurnScheduler

  private var currentEntity: Option[Entity] = None
  private var nextEntity: Option[Entity] = None

  def GetNextTurn(gameVelocity:Int): Unit = {
    currentEntity match {
      case Some(e) => e.ResetBar()
      case None =>
    }
    currentEntity = nextEntity
    if scheduler.ShowEntityList.nonEmpty then
      while scheduler.CompletedEntities().isEmpty do scheduler.AddAllBars(gameVelocity)
      nextEntity= Some(scheduler.CurrentTurn)
  }

  def addEntity(entity: Entity): Unit =
    scheduler.AddEntity(entity)

  def AvailableActions(entity:Entity) : ListBuffer[String] = entity.AvailableActions

  def executeAction(action:Action,source:Source,target:Target) : Unit =
    try source.doAction(action,target)
    catch
      case e1 : Exception => println(e1.getMessage)

  def resetGame() : Unit =
    scheduler = new TurnScheduler
    currentEntity = None
    nextEntity = None

  override def update(subject: Subject[String], response: String): Unit =
    println(response)

  def innit():Unit = {
    val archerFactory = new ArcherFactory
    val BWFactory = new BlackWizardFactory
    val enemyFactory = new EnemyFactory
    val knightFactory = new KnightFactory
    val thiefFactory = new ThiefFactory
    val WWFactory = new WhiteWizardFactory

    val healingFactory = new HealingFactory
    val MSFactory = new MagicStrengthFactory
    val RMFactory = new RestoreManaFactory
    val strengthFactory = new StrengthFactory

    val bowFactory = new BowFactory
    val daggerFactory = new DaggerFactory
    val staffFactory = new StaffFactory
    val swordFactory = new SwordFactory
    val wandFactory = new WandFactory

    val J1 : Player = Player("J1")
    val J2 : Player = Player("J2")
    val Items_Num = Random.between(1,11)
    val Entities_Num = Random.between(1,11)
    var id_random = Random.between(1,7)
    for i <- 1 to Entities_Num do {
      id_random = Random.between(1,7)
      id_random match{
        case 1 => J1.Summon(archerFactory.make())
          J2.Summon(archerFactory.make())
        case 2 => J1.Summon(BWFactory.make())
          J2.Summon(BWFactory.make())
        case 3 => J1.Summon(enemyFactory.make())
          J2.Summon(enemyFactory.make())
        case 4 => J1.Summon(knightFactory.make())
          J2.Summon(knightFactory.make())
        case 5 => J1.Summon(thiefFactory.make())
          J2.Summon(thiefFactory.make())
        case 6 => J1.Summon(WWFactory.make())
          J2.Summon(WWFactory.make())
      }
    }
    for i <- 1 to Items_Num do {
      id_random = Random.between(1, 10)
      id_random match {
        case 1 => J1.ItemsList += healingFactory.make()
          J2.ItemsList += healingFactory.make()
        case 2 => J1.ItemsList += MSFactory.make()
          J2.ItemsList += MSFactory.make()
        case 3 => J1.ItemsList += RMFactory.make()
          J2.ItemsList += RMFactory.make()
        case 4 => J1.ItemsList += strengthFactory.make()
          J2.ItemsList += strengthFactory.make()
        case 5 => J1.ItemsList += bowFactory.make()
          J2.ItemsList += bowFactory.make()
        case 6 => J1.ItemsList += daggerFactory.make()
          J2.ItemsList += daggerFactory.make()
        case 7 => J1.ItemsList += staffFactory.make()
          J2.ItemsList += staffFactory.make()
        case 8 => J1.ItemsList += swordFactory.make()
          J2.ItemsList += swordFactory.make()
        case 9 => J1.ItemsList += wandFactory.make()
          J2.ItemsList += wandFactory.make()
      }
    }
  }