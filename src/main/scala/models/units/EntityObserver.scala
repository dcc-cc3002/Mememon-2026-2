package cl.uchile.dcc.models.units

/** Receives notifications when a unit is defeated. */
trait EntityObserver:
  /** Reports that the supplied unit has reached zero hit points.
    *
    * @param entity the defeated unit
    */
  def onEntityDefeated(entity: Entity): Unit
