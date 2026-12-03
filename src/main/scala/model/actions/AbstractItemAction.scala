package cl.uchile.dcc
package model.actions

import model.items.Item

import scala.collection.mutable.ListBuffer

/** Base abstract class for item-related actions such as equipping weapons or consuming potions.
  *
  * @constructor Creates an item action with the specified name.
  * @param actionName The name of the item action.
  */
abstract class AbstractItemAction(actionName: String)
    extends AbstractAction(actionName)
    with ItemAction:
  private val allowed: ListBuffer[Item] = ListBuffer.empty

  /** @inheritdoc */
  override def allowedItems: List[Item] = allowed.toList

  /** @inheritdoc */
  override def registerAllowedItem(item: Item): Unit =
    allowed += item
