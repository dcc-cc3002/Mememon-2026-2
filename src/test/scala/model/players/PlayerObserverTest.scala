package cl.uchile.dcc
package model.players

import model.units.{Enemy, Knight}
import model.observers.CountingObserver

class PlayerObserverTest extends munit.FunSuite:
  var knight: Option[Knight] = None
  var enemy: Option[Enemy] = None
  var player: Option[PlayerContract] = None
  var observer: Option[CountingObserver[PlayerContract]] = None

  override def beforeEach(context: BeforeEach): Unit = {
    knight = Some(new Knight("Juan", 100, 10, 50, None, Nil))
    enemy = Some(new Enemy("Malo", 100, 25, 10, 40))
    player = Some(new Player(List(knight.get, enemy.get)))
    observer = Some(new CountingObserver[PlayerContract])
    knight.get.attach(player.get)
    enemy.get.attach(player.get)
    player.get.attach(observer.get)
  }

  // Partition tests
  test("A player notifies its observers when all its units are defeated"):
    knight.get.takeDamage(100)
    enemy.get.takeDamage(100)
    assertEquals(player.get.defeated(), true)
    assertEquals(observer.get.notifications, 1)

  test("The defeated player sends itself as the notification"):
    knight.get.takeDamage(100)
    enemy.get.takeDamage(100)
    assertEquals(observer.get.lastNotification, Some(player.get))

  test("A player does not notify while one of its units is alive"):
    knight.get.takeDamage(100)
    assertEquals(player.get.defeated(), false)
    assertEquals(observer.get.notifications, 0)


  // Edge case tests
  test("A player with a single unit notifies when that unit is defeated"):
    val single = new Knight("Diego", 10, 10, 50, None, Nil)
    val singlePlayer = new Player(List(single))
    single.attach(singlePlayer)
    singlePlayer.attach(observer.get)
    single.takeDamage(10)
    assertEquals(observer.get.notifications, 1)

  test("A defeated player does not notify again if its units take more damage"):
    knight.get.takeDamage(100)
    enemy.get.takeDamage(100)
    enemy.get.takeDamage(100)
    assertEquals(observer.get.notifications, 1)
