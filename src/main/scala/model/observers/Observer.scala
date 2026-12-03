package cl.uchile.dcc
package model.observers

/** Contract for the objects that react when a subject they observe sends a notification.
 *
 * @tparam T The type of the notifications this observer receives.
 */
trait Observer[T] {
  /** Reacts to a notification sent by a subject.
   *
   * @param subject The subject that sent the notification.
   * @param response The notification sent by the subject.
   */
  def update(subject: Subject[T], response: T): Unit
}