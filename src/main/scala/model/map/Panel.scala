package cl.uchile.dcc
package model.map

import model.entities.Entity
import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.exceptions.{InvalidInput, InvalidPanelToMove, InvalidWeaponToSpell, NotEnoughMana, WeaponUnequipped}
import model.interactions.Target

import cl.uchile.dcc.model.actions.actionTypes.UnequipWeapon
import cl.uchile.dcc.model.items.weapons.MagicWeapon

import scala.collection.mutable.ListBuffer

/** Represents a single grid tile on the battlefield map.
 *
 * A panel stores its `(x, y)` coordinates, the entities currently occupying it, and references
 * to its orthogonal adjacent panels (`north`, `south`, `east`, `west`).
 *
 * @constructor Creates a new panel at the specified grid coordinates.
 * @param x The horizontal coordinate of the panel.
 * @param y The vertical coordinate of the panel.
 */
class Panel(val x: Int, val y: Int) extends Target:
  private val entityList: ListBuffer[Entity] = ListBuffer.empty

  private var _north: Option[Panel] = None
  private var _south: Option[Panel] = None
  private var _east: Option[Panel] = None
  private var _west: Option[Panel] = None

  /** Returns the adjacent panel to the north `(x, y + 1)`, if any. */
  def north: Option[Panel] = _north

  /** Returns the adjacent panel to the south `(x, y - 1)`, if any. */
  def south: Option[Panel] = _south

  /** Returns the adjacent panel to the east `(x + 1, y)`, if any. */
  def east: Option[Panel] = _east

  /** Returns the adjacent panel to the west `(x - 1, y)`, if any. */
  def west: Option[Panel] = _west

  private[map] def setNorth(panel: Option[Panel]): Unit = _north = panel
  private[map] def setSouth(panel: Option[Panel]): Unit = _south = panel
  private[map] def setEast(panel: Option[Panel]): Unit = _east = panel
  private[map] def setWest(panel: Option[Panel]): Unit = _west = panel

  /** Places an entity onto this panel.
   *
   * @param entity The entity to add.
   */
  def addEntity(entity: Entity): Unit =
    if !entityList.contains(entity) then entityList += entity

  /** Removes an entity from this panel.
   *
   * @param entity The entity to remove.
   */
  def removeEntity(entity: Entity): Unit =
    entityList -= entity

  /** Returns an immutable snapshot of the entities currently occupying this panel.
   *
   * @return A list of entities on this panel.
   */
  def entities: List[Entity] = entityList.toList

  /** @inheritdoc */
  override def unequipWeapon(): Unit =
    throw new InvalidInput("A panel does not have an equipped weapon")

  /** @inheritdoc */
  override def receiveDamageFromKnight(source: Knight): Unit =
    throw new InvalidInput("A panel cannot receive physical damage")

  /** @inheritdoc */
  override def receiveDamageFromThief(source: Thief): Unit =
    throw new InvalidInput("A panel cannot receive physical damage")

  /** @inheritdoc */
  override def receiveDamageFromArcher(source: Archer): Unit =
    throw new InvalidInput("A panel cannot receive physical damage")

  /** @inheritdoc */
  override def receiveDamageFromWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput("A panel cannot receive physical damage")

  /** @inheritdoc */
  override def receiveDamageFromBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput("A panel cannot receive physical damage")

  /** @inheritdoc */
  override def receiveDamageFromEnemy(source: Enemy): Unit =
    throw new InvalidInput("A panel cannot receive physical damage")

  /** @inheritdoc */
  override def equipWeaponToArcher(source: Archer): Unit =
    throw new InvalidInput(s"${source.name} cannot equip a panel")

  /** @inheritdoc */
  override def equipWeaponToKnight(source: Knight): Unit =
    throw new InvalidInput(s"${source.name} cannot equip a panel")

  /** @inheritdoc */
  override def equipWeaponToThief(source: Thief): Unit =
    throw new InvalidInput(s"${source.name} cannot equip a panel")

  /** @inheritdoc */
  override def equipWeaponToWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot equip a panel")

  /** @inheritdoc */
  override def equipWeaponToBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot equip a panel")

  /** @inheritdoc */
  override def usePotionOnArcher(source: Archer): Unit =
    throw new InvalidInput(s"${source.name} cannot consume a panel")

  /** @inheritdoc */
  override def usePotionOnThief(source: Thief): Unit =
    throw new InvalidInput(s"${source.name} cannot consume a panel")

  /** @inheritdoc */
  override def usePotionOnKnight(source: Knight): Unit =
    throw new InvalidInput(s"${source.name} cannot consume a panel")

  /** @inheritdoc */
  override def usePotionOnWhiteWizard(source: WhiteWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot consume a panel")

  /** @inheritdoc */
  override def usePotionOnBlackWizard(source: BlackWizard): Unit =
    throw new InvalidInput(s"${source.name} cannot consume a panel")

  /** @inheritdoc */
  override def receiveHeal(source: WhiteWizard): Unit =
    throw new InvalidInput("A panel cannot be healed")

  /** @inheritdoc */
  override def receivePurification(source: WhiteWizard): Unit =
    throw new InvalidInput("A panel cannot be purified")

  /** @inheritdoc */
  override def receiveMeteorite(source: BlackWizard): Unit =
    source.castSpell(50) { (magicDamage, multiplier) =>
      val totalDamage = (magicDamage * multiplier).toInt
      for entity <- entityList.toList do
        entity.receiveDamageFromMeteorite(totalDamage)
    }

  /** @inheritdoc */
  override def receiveThunder(source: BlackWizard): Unit =
    throw new InvalidInput("Thunder cannot target a panel directly")

  /** @inheritdoc */
  override def executeMovement(source: BlackWizard): Unit = move(source)

  /** @inheritdoc */
  override def executeMovement(source: WhiteWizard): Unit = move(source)

  /** @inheritdoc */
  override def executeMovement(source: Archer): Unit = move(source)

  /** @inheritdoc */
  override def executeMovement(source: Thief): Unit = move(source)

  /** @inheritdoc */
  override def executeMovement(source: Knight): Unit = move(source)

  /** @inheritdoc */
  override def executeMovement(source: Enemy): Unit = move(source)

  private def move(source: Entity): Unit =
    source.currentPosition match
      case Some(originalPanel) =>
        val isAdjacent =
          originalPanel.north.contains(this) ||
            originalPanel.south.contains(this) ||
            originalPanel.east.contains(this) ||
            originalPanel.west.contains(this)
        if !isAdjacent then
          throw new InvalidPanelToMove(
            s"${source.name} cannot move from (${originalPanel.x}, ${originalPanel.y}) to non-adjacent panel ($x, $y)"
          )
        else
          originalPanel.removeEntity(source)
          this.addEntity(source)
          source.setPosition(Some(this))
      case None =>
        throw new InvalidPanelToMove(s"${source.name} does not have an initial position on the map")
