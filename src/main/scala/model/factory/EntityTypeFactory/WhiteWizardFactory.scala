package cl.uchile.dcc
package model.factory.EntityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.WhiteWizard

/** Concrete factory responsible for creating [[WhiteWizard]] instances.
 *
 * @constructor Creates a factory configured with default stats for new WhiteWizard units.
 */
class WhiteWizardFactory(initialHp: Int = 50, initialDefense: Int = 50, initialWeight: Int = 50, initialMana: Int = 50) extends EntityFactory:

  /** @inheritdoc */
  override def make(): Entity = new WhiteWizard(initialHp, initialDefense, initialWeight, initialMana)
