package cl.uchile.dcc
package model.factory.entityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.Thief

/** Concrete factory responsible for creating [[Thief]] instances.
 *
 * @constructor Creates a factory configured with default stats for new Thief units.
 */
class ThiefFactory(initialHp: Int = 50, initialDefense: Int = 50, initialWeight: Int = 50) extends EntityFactory:

  /** @inheritdoc */
  override def make(): Entity = new Thief(initialHp, initialDefense, initialWeight)
