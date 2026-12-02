package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Named effect that can be applied to a character. */
trait Effect:
  /** Display name of this effect. */
  def name: String
