package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.enemy.Enemy

/** Concrete factory responsible for creating [[Enemy]] instances.
 *
 * @constructor Creates a factory configured with default stats for new Enemy units.
 */
class EnemyFactory(initialAttack: Int = 50, initialHp: Int = 50, initialDefense: Int = 50, initialWeight: Int = 50) extends EntityFactory:

  /** @inheritdoc */
  override def make(): Entity = new Enemy(initialAttack, initialHp, initialDefense, initialWeight)
