package cl.uchile.dcc
package modelTest.entityTest.enemyTest

import munit.FunSuite

class EnemyTest extends FunSuite:
  test("Enemy innit works") {
    val MyEnemy: Enemy = new Enemy("Enemy", 100, 100, 100, 100)
    assertEquals(MyEnemy.Name, "Enemy")
    assertEquals(MyEnemy.HP, 100)
    assertEquals(MyEnemy.Defense, 100)
    assertEquals(MyEnemy.Weight, 100)
    assertEquals(MyEnemy.Attack, 100)
  }
