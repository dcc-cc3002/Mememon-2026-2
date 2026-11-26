package cl.uchile.dcc
package model.observers

/** Contract for the objects that notify their observers when something happens to them.
 *
 * @tparam T The type of the notifications this subject sends.
 */
trait Subject[T] {
  /** Subscribes an observer, so it receives the next notifications. Does nothing if it is already subscribed.
   *
   * @param observer The observer to subscribe.
   */
  def attach(observer: Observer[T]): Unit

  /** Unsubscribes an observer, so it no longer receives notifications. Does nothing if it is not subscribed.
   *
   * @param observer The observer to unsubscribe.
   */
  def detach(observer: Observer[T]): Unit

  /** Sends a notification to every subscribed observer.
   *
   * @param notification The notification to send.
   */
  def notifyObservers(notification: T): Unit
}