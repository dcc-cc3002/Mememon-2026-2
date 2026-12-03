package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.enemy.Enemy

class EnemyFactory extends EntityFactory:
  override def make(factory: EntityFactory): Entity = new Enemy(50,50,50,50)
