package cl.uchile.dcc
package model.actions

import cl.uchile.dcc.model.items.Item

import scala.collection.mutable.ListBuffer

/** Marker and contract trait for actions that interact with usable [[Item]] instances. */
trait ItemAction extends Action:

  /** Returns the list of registered usable items associated with this action.
   *
   * @return An immutable list of allowed items.
   */
  def allowedItems: List[Item]

  /** Registers an item as a valid usable object for this action.
   *
   * @param item The item to register.
   */
  def registerAllowedItem(item: Item): Unit
