package cl.uchile.dcc
package modelTest.entityTest.enemyTest

import cl.uchile.dcc.model.entities.enemy.Enemy
import munit.FunSuite

class EnemyTest extends FunSuite:
  test("Enemy innit works") {
    val MyEnemy: Enemy = new Enemy(100, 100, 100, 100)
    assertEquals(MyEnemy.name, "Enemy")
    assertEquals(MyEnemy.hp, 100)
    assertEquals(MyEnemy.defense, 100)
    assertEquals(MyEnemy.weight, 100)
    assertEquals(MyEnemy.attackPoints, 100)
  }
