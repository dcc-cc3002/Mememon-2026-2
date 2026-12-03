package cl.uchile.dcc
package model.observers

/** Observer used in the tests, which counts the notifications it receives and saves the last one.
 *
 * @tparam T The type of the notifications it receives.
 */
class CountingObserver[T] extends Observer[T] {
  private var count: Int = 0
  private var last: Option[T] = None

  /** Returns the number of notifications received. */
  def notifications: Int = count

  /** Returns the last notification received, or None if it did not receive any. */
  def lastNotification: Option[T] = last

  override def update(subject: Subject[T], response: T): Unit = {
    count += 1
    last = Some(response)
  }
}