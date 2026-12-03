package cl.uchile.dcc
package model.units

import model.actions.{Attack, Meteor}
import model.observers.CountingObserver
import model.panels.Panel
import model.usable.{Sword, Wand}

class DefeatNotificationTest extends munit.FunSuite:
  var knight: Option[Knight] = None
  var enemy: Option[Enemy] = None
  var observer: Option[CountingObserver[UnitsCommon]] = None

  override def beforeEach(context: BeforeEach): Unit = {
    knight = Some(new Knight("Juan", 100, 10, 50, Some(new Sword("Excalibur", 30, 10, None)), Nil))
    enemy = Some(new Enemy("Malo", 100, 25, 10, 40))
    observer = Some(new CountingObserver[UnitsCommon])
    enemy.get.attach(observer.get)
  }

  // Partition tests
  test("A unit notifies its observers when its health reaches 0"):
    enemy.get.takeDamage(100)
    assertEquals(observer.get.notifications, 1)

  test("The defeated unit sends itself as the notification"):
    enemy.get.takeDamage(100)
    assertEquals(observer.get.lastNotification, Some(enemy.get))

  test("A unit does not notify when it survives the damage"):
    enemy.get.takeDamage(99)
    assertEquals(observer.get.notifications, 0)

  test("A character also notifies when it is defeated"):
    knight.get.attach(observer.get)
    knight.get.takeDamage(100)
    assertEquals(observer.get.lastNotification, Some(knight.get))

  test("A unit defeated by an attack notifies its observers"):
    enemy.get.takeDamage(80)
    knight.get.doAction(new Attack("Hiper mega ataque"), enemy.get)
    assertEquals(enemy.get.health, 0)
    assertEquals(observer.get.notifications, 1)


  // Edge case tests
  test("A defeated unit that takes more damage does not notify again"):
    enemy.get.takeDamage(100)
    enemy.get.takeDamage(10)
    assertEquals(observer.get.notifications, 1)

  test("A unit with 1 health point notifies when it takes 1 point of damage"):
    enemy.get.takeDamage(99)
    enemy.get.takeDamage(1)
    assertEquals(observer.get.notifications, 1)

  test("Damage of 0 points does not notify"):
    enemy.get.takeDamage(0)
    assertEquals(observer.get.notifications, 0)