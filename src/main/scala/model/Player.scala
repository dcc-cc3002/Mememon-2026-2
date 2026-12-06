package cl.uchile.dcc
package model

import model.units.gameUnit

/**A player controls some units and is defeated if it has no units alive
 * 
 * @param units the units controlled by the playuer
 * @constructor creates a player that control the proper units
 */

class Player(val units: List[gameUnit]) {
  def isDefeated: Boolean = {
    units.forall(_.isDefeated)
  }
  def aliveUnits: List[gameUnit] = {
    units.filterNot(_.isDefeated)
  }
}