package cl.uchile.dcc.models.items

/** Explicit potion categories and effects. */
enum PotionKind:
  /** Restores hit points. */
  case Health
  /** Increases defense. */
  case Fortitude
  /** Restores mana. */
  case Mana
  /** Boosts the next spell's magic damage. */
  case MagicStrength
