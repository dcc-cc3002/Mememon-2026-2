package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.Archer

/** Concrete factory responsible for creating [[Archer]] instances.
 *
 * @constructor Creates a factory configured with default stats for new Archer units.
 */
class ArcherFactory(initialHp: Int = 50, initialDefense: Int = 50, initialWeight: Int = 50) extends EntityFactory:

  /** @inheritdoc */
  override def make(): Entity = new Archer(initialHp, initialDefense, initialWeight)
