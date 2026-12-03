package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard

class WhiteWizardFactory extends EntityFactory:
  override def make(factory: EntityFactory): Entity = new WhiteWizard(50, 50, 50,50)
