package cl.uchile.dcc
package model.observers

import model.units.{Enemy, UnitsCommon}

class BaseSubjectTest extends munit.FunSuite:
  var subject: Option[Enemy] = None
  var observer: Option[CountingObserver[UnitsCommon]] = None

  override def beforeEach(context: BeforeEach): Unit = {
    subject = Some(new Enemy("Malo", 100, 25, 10, 40))
    observer = Some(new CountingObserver[UnitsCommon])
  }

  // Partition tests
  test("An attached observer receives the notification"):
    subject.get.attach(observer.get)
    subject.get.notifyObservers(subject.get)
    assertEquals(observer.get.notifications, 1)
    assertEquals(observer.get.lastNotification, Some(subject.get))

  test("Every attached observer receives the notification"):
    val other = new CountingObserver[UnitsCommon]
    subject.get.attach(observer.get)
    subject.get.attach(other)
    subject.get.notifyObservers(subject.get)
    assertEquals(observer.get.notifications, 1)
    assertEquals(other.notifications, 1)

  test("A detached observer does not receive the notification"):
    subject.get.attach(observer.get)
    subject.get.detach(observer.get)
    subject.get.notifyObservers(subject.get)
    assertEquals(observer.get.notifications, 0)

  // Edge case tests
  test("An observer attached twice receives the notification only once"):
    subject.get.attach(observer.get)
    subject.get.attach(observer.get)
    subject.get.notifyObservers(subject.get)
    assertEquals(observer.get.notifications, 1)
