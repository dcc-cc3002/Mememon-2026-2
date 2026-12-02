package cl.uchile.dcc.models.factories

import cl.uchile.dcc.models.units.Enemy

/** Creates enemy units for the opposing group. */
trait EnemyFactory:
  /** Creates an enemy with random initial statistics.
    * @return a new enemy unit
    */
  def createEnemy(): Enemy
