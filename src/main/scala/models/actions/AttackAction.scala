package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Performs attacks through source, action and target dispatch. */
class AttackAction extends Action:
  /** Stable action identifier. */
  override def id: String = "attack"
  /** Validates a character and dispatches its attack to the target. */
  override def executeByCharacter(source: Character, target: Target): Boolean =
    require(source.hp > 0, "A defeated unit cannot perform actions.")
    require(source.equippedWeapon.isDefined, "A character must equip a weapon before attacking.")
    target.receiveAttackFromCharacter(this, source)
  /** Validates an enemy and dispatches its attack to the target. */
  override def executeByEnemy(source: Enemy, target: Target): Boolean =
    require(source.hp > 0, "A defeated unit cannot perform actions.")
    target.receiveAttackFromEnemy(this, source)
