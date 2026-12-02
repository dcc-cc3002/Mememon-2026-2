package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Weapon categories used by class equipment rules. */
enum WeaponKind:
  /** Common sword category. */
  case Sword
  /** Common dagger category. */
  case Dagger
  /** Common bow category. */
  case Bow
  /** Magical wand category. */
  case Wand
  /** Magical staff category. */
  case MagicStaff
