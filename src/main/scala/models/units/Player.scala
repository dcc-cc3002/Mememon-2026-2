package cl.uchile.dcc.models.units
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Stores the game units controlled by a player.
  *
  * @param playerUnits the game units controlled by this player
  */
class Player(var playerUnits: List[Entity] = List.empty):
  /** Returns whether every unit in the roster has been defeated.
    *
    * @return `true` if no living unit remains
    */
  def isDefeated: Boolean = playerUnits.forall(_.hp <= 0)
