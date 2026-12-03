package cl.uchile.dcc
package model.patronObserver

/** Represents an observable subject capable of registering and notifying [[Observer]] instances.
 *
 * @tparam T The type of notification payload sent to observers.
 */
trait Subject[T]:

  /** Subscribes an observer to receive notifications from this subject.
   *
   * @param observer The observer to attach.
   */
  def attach(observer: Observer[T]): Unit

  /** Unsubscribes a previously attached observer from this subject.
   *
   * @param observer The observer to detach.
   */
  def detach(observer: Observer[T]): Unit

  /** Broadcasts a notification to all currently attached observers.
   *
   * @param notification The payload to deliver to each observer.
   */
  def notifyObservers(notification: T): Unit
