package cl.uchile.dcc.models.items
import cl.uchile.dcc.models.units.*
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*

/** Consumable target that applies one effect and removes itself from inventory.
  *
  * @param name the display name of this potion
  */
abstract class Potion(val name: String) extends Effect with Target:
  /** Category identifying the effect without runtime type inspection. */
  def kind: PotionKind
  /** Indicates whether this potion can affect the supplied character.
    *
    * @param character the character attempting to use the potion
    * @return `true` if the potion is usable by that character
    */
  def canUse(character: Character): Boolean = true
  /** Applies this potion's effect to a character.
    *
    * @param character the character receiving the effect
    */
  def applyTo(character: Character): Unit
  /** Receives a potion-use action when this potion belongs to the source.
    *
    * @param action the action requesting potion use
    * @param source the character consuming the potion
    * @return `true` if the potion was applied and consumed
    */
  override def receivePotion(action: UsePotionAction, source: Character): Boolean =
    require(source.hp > 0, "A defeated unit cannot use potions.")
    if !source.inventory.contains(this) || action.potion.exists(_ ne this) || !canUse(source) then false
    else
      applyTo(source)
      source.inventory = source.inventory.filterNot(_ eq this)
      true
