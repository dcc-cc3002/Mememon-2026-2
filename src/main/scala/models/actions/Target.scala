package cl.uchile.dcc.models.actions
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.board.*

/** Final Double Dispatch endpoint for action, source and target combinations.
  * Unsupported interactions return `false`; compatible targets override the
  * callback corresponding to their interaction contract.
  */
trait Target:
  /** Applies an attack from a character, when supported.
    *
    * @param action the attack being received
    * @param source the character performing the attack
    * @return whether the attack was accepted
    */
  def receiveAttackFromCharacter(action: AttackAction, source: Character): Boolean = false
  /** Applies an attack from an enemy, when supported.
    *
    * @param action the attack being received
    * @param source the enemy performing the attack
    * @return whether the attack was accepted
    */
  def receiveAttackFromEnemy(action: AttackAction, source: Enemy): Boolean = false
  /** Handles a character's equip action.
    *
    * @param action the equipment action being received
    * @param source the character performing the action
    * @return whether the equipment action succeeded
    */
  def receiveEquipFromCharacter(action: EquipAction, source: Character): Boolean = false
  /** Handles an enemy's equip action.
    *
    * @param action the equipment action being received
    * @param source the enemy performing the action
    * @return whether the equipment action succeeded
    */
  def receiveEquipFromEnemy(action: EquipAction, source: Enemy): Boolean = false
  /** Applies healing from a mage.
    *
    * @param action the healing spell being received
    * @param source the mage casting the spell
    * @return whether healing was applied
    */
  def receiveHeal(action: HealAction, source: MagicianCharacter): Boolean = false
  /** Applies purification from a mage.
    *
    * @param action the purification spell being received
    * @param source the mage casting the spell
    * @return whether purification was applied
    */
  def receivePurify(action: PurifyAction, source: MagicianCharacter): Boolean = false
  /** Applies dark damage from a thunder spell.
    *
    * @param action the thunder spell being received
    * @param source the mage casting the spell
    * @return whether damage was applied
    */
  def receiveThunder(action: ThunderAction, source: MagicianCharacter): Boolean = false
  /** Applies a panel-wide meteorite spell.
    *
    * @param action the meteorite spell being received
    * @param source the mage casting the spell
    * @return whether at least one unit was affected
    */
  def receiveMeteorite(action: MeteoriteAction, source: MagicianCharacter): Boolean = false
  /** Moves a character into this panel.
    *
    * @param action the movement action being received
    * @param source the character being moved
    * @return whether the movement succeeded
    */
  def receiveMoveFromCharacter(action: MoveAction, source: Character): Boolean = false
  /** Moves an enemy into this panel.
    *
    * @param action the movement action being received
    * @param source the enemy being moved
    * @return whether the movement succeeded
    */
  def receiveMoveFromEnemy(action: MoveAction, source: Enemy): Boolean = false
  /** Uses a potion on a character.
    *
    * @param action the potion action being received
    * @param source the character using the potion
    * @return whether the potion was consumed
    */
  def receivePotion(action: UsePotionAction, source: Character): Boolean = false
