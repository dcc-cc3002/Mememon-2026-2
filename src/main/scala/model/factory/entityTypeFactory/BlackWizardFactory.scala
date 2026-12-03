package cl.uchile.dcc
package model.factory.entityTypeFactory

import model.factory.EntityFactory

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.BlackWizard

/** Concrete factory responsible for creating [[BlackWizard]] instances.
 *
 * @constructor Creates a factory configured with default stats for new BlackWizard units.
 */
class BlackWizardFactory(initialHp: Int = 50, initialDefense: Int = 50, initialWeight: Int = 50, initialMana: Int = 50) extends EntityFactory:

  /** @inheritdoc */
  override def make(): Entity = new BlackWizard(initialHp, initialDefense, initialWeight, initialMana)