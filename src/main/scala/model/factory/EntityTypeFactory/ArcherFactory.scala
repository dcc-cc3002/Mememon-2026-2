package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.Archer

class ArcherFactory extends EntityFactory:
  override def make(factory: EntityFactory): Entity = new Archer(50,50,50)
