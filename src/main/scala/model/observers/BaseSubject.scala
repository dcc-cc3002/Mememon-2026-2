package cl.uchile.dcc
package model.observers
import scala.collection.mutable

/** Reusable implementation of a subject that keeps its observers and notifies them.
 *
 * The observers are kept in insertion order and without duplicates, so each one is
 * notified once per notification. The constructor is protected, so this class can only
 * be used by extending it.
 *
 * @tparam T The type of the notifications this subject sends.
 */
class BaseSubject[T] protected () extends Subject[T] {
  private val observers: mutable.Set[Observer[T]] = mutable.LinkedHashSet.empty[Observer[T]]

  override def attach(observer: Observer[T]): Unit =
    observers += observer

  override def detach(observer: Observer[T]): Unit =
    observers -= observer

  override def notifyObservers(notification: T): Unit = {
    for (observer <- observers) {
      observer.update(this, notification)
    }
  }
}
