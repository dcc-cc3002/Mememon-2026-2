package cl.uchile.dcc
package model.patronObserver

/** Represents an observer that reacts to state notifications emitted by a [[Subject]].
 *
 * @tparam T The type of notification payload received from observed subjects.
 */
trait Observer[T]:

  /** Receives an update notification from an observed subject.
   *
   * @param subject The subject instance that triggered the notification.
   * @param response The notification payload describing the state change.
   */
  def update(subject: Subject[T], response: T): Unit
