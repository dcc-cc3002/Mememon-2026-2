package cl.uchile.dcc
package model.interactions

import model.actions.Action

/** Represents any game entity capable of initiating and executing an [[Action]] on a [[Target]]. */
trait Source:

  /** Executes the given action against the specified target using double dispatch.
   *
   * @param action The action to perform.
   * @param target The target receiving the action.
   */
  def doAction(action: Action, target: Target): Unit
