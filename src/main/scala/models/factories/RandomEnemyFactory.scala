package cl.uchile.dcc.models.factories

import cl.uchile.dcc.models.units.Enemy
import scala.util.Random

/** Creates enemies with randomized combat statistics.
  * @param random source used to generate enemy statistics
  */
class RandomEnemyFactory(private val random: Random = new Random()) extends EnemyFactory:
  private var sequence = 0

  /** Creates an enemy with independently randomized combat attributes.
    * @return the newly created enemy
    */
  override def createEnemy(): Enemy =
    sequence += 1
    new Enemy(
      s"Enemy-$sequence",
      random.between(80, 141),
      random.between(5, 16),
      random.between(8, 26),
      random.between(10, 31)
    )
