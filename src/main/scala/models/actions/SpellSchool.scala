package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Spell categories used by mage-class casting rules. */
enum SpellSchool:
  /** Light magic used by white mages. */
  case Light
  /** Dark magic used by black mages. */
  case Dark
