package cl.uchile.dcc.models.units

/** Receives notifications when a player's group has no living units. */
trait PlayerObserver:
  /** Reports that the supplied player's group has been defeated.
    *
    * @param player the defeated player's group
    */
  def onPlayerDefeated(player: Player): Unit
