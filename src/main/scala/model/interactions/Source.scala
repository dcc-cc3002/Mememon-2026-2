package cl.uchile.dcc
package model.interactions

import model.actions.Action

trait Source:
  def doAction(action:Action,target:Target): Unit
  