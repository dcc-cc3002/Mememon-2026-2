package cl.uchile.dcc
package model.actions

import cl.uchile.dcc.model.Source
import cl.uchile.dcc.model.Target

/** Something that a source can do to a target
 * an action only decides which message is sent to the target,
 *    and the target is the one that can perform what the action indicates*/

trait Action {
  def id: String
  def doAction(source: Source, target: Target): Unit
}