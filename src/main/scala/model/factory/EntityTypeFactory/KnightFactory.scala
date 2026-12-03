package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.Knight

class KnightFactory extends EntityFactory:
  override def make(factory: EntityFactory): Entity = new Knight(50, 50, 50)
