package cl.uchile.dcc
package model.actions

import model.{Source, Target}

/** It makes the character consume a potion
 * @constructor creates a consumePotion action */

class ConsumePotion extends Action {
  override def id: String = "consumePotion"
  override def doAction(source: Source, target: Target): Unit = {
    target.receivePotion(source)
  }
}