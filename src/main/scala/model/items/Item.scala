package cl.uchile.dcc
package model.items

import model.interactions.Target

/** Represents an equippable or consumable item that can serve as a [[Target]] of item actions. */
trait Item extends Target:

  /** Returns the display name of the item.
   *
   * @return The item name.
   */
  def name: String
