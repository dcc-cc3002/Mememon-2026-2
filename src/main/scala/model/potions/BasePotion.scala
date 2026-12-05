package cl.uchile.dcc
package model.potions

import model.{Potion, Source, Target}

import cl.uchile.dcc.model.actions.Action

abstract class BasePotion(val name: String) extends Potion with Target {
  def applyEffect(character: Character): Unit

  override def receiveAction(source: Source): Unit = {
    source.consumePotion(this)
  }
}