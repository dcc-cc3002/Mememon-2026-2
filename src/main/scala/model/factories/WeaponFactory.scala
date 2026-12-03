package cl.uchile.dcc
package model.factories

import model.usable.Weapon

/** Contract for the factories that create weapons. */
trait WeaponFactory {
  /** Creates a new weapon, without an owner, with the current values of the factory. */
  def make(): Weapon
}
