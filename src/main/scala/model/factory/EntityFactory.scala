package cl.uchile.dcc
package model.factory

import model.entities.Entity

/** Factory contract for instantiating combatant [[Entity]] instances. */
trait EntityFactory:

  /** Creates and returns a new [[Entity]] instance.
   *
   * @return A newly constructed entity.
   */
  def make(): Entity
