package cl.uchile.dcc
package model.actions

import model.{Source, Target}

/** attacks the target with the physical attack points of the source
 * @constructor it creates an attack action */

class Attack() extends Action {
  override def id: String = "attack"

  override def doAction(source: Source, target: Target): Unit = {
    target.receiveAttack(source)
  }
}