package cl.uchile.dcc
package model.factories
import model.usable.Potion

/** Contract for the factories that create potions. */
trait PotionFactory {
  /** Creates a new potion with the current values of the factory. */
  def make(): Potion
}