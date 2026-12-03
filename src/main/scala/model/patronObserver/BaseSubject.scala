package cl.uchile.dcc
package model.patronObserver

import scala.collection.mutable

/** Base mixin providing standard observer management for [[Subject]] implementations.
 *
 * @tparam T The type of notification payload broadcast to observers.
 */
trait BaseSubject[T] extends Subject[T]:
  private val observers: mutable.Set[Observer[T]] = mutable.LinkedHashSet.empty[Observer[T]]

  /** @inheritdoc */
  override def attach(observer: Observer[T]): Unit =
    observers += observer

  /** @inheritdoc */
  override def detach(observer: Observer[T]): Unit =
    observers -= observer

  /** @inheritdoc */
  override def notifyObservers(notification: T): Unit =
    for observer <- observers.toList do observer.update(this, notification)
