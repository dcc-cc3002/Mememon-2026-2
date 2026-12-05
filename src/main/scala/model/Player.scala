package cl.uchile.dcc
package model

import model.units.Unit

class Player(val units: List[Unit]) {
  def isDefeated: Boolean = {
    units.forall(_.isDefeated)
  }
  def aliveUnits: List[Unit] = {
    units.filterNot(_.isDefeated)
  }
}