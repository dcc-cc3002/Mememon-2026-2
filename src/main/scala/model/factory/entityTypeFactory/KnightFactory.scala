package cl.uchile.dcc
package model.factory.entityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.Knight

/** Concrete factory responsible for creating [[Knight]] instances.
 *
 * @constructor Creates a factory configured with default stats for new Knight units.
 */
class KnightFactory(initialHp: Int = 50, initialDefense: Int = 50, initialWeight: Int = 50) extends EntityFactory:

  /** @inheritdoc */
  override def make(): Entity = new Knight(initialHp, initialDefense, initialWeight)
