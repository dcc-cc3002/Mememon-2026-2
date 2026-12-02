package cl.uchile.dcc
package model.patronObserver

trait Observer[T]{
  def update(subject: Subject[T], response: T): Unit
}
