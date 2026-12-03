package cl.uchile.dcc
package model.actions

import model.usable.Potion

/** Action to consume a potion. The potion to consume is the target of the action.
 *
 * @param name The name of the action.
 * @param objects The potions the action can use.
 */
class ConsumePotion(val name: String, val objects: List[Potion]) extends ActionWithUsable {
  override def execute(source: Source, target: Target): Boolean =
    source.consumePotionTo(target)
}