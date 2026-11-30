package cl.uchile.dcc
package model.actions

import cl.uchile.dcc.model.items.Item

import scala.collection.mutable.ListBuffer

abstract class ItemAction(Name:String) extends AbstractAction(Name):
  protected val Allowed : ListBuffer[Item] = ListBuffer.empty
