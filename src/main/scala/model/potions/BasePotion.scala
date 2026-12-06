package cl.uchile.dcc
package model.potions

import model.{Potion, Source, Target}
import model.units.Character
import cl.uchile.dcc.model.actions.Action

/** base class of every potion
 * @param name is the name of the potion
 * @constructor creates a potion with a given name*/

abstract class BasePotion(val name: String) extends Potion with Target {
  def applyEffect(character: Character): Unit

  override def receivePotion(source: Source): Unit = {
    source.consumePotion(this)
  }
}