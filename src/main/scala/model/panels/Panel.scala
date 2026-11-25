package cl.uchile.dcc
package model.panels

import model.actions.Source
import model.units.{Character, UnitsCommon}
import model.exceptions.InvalidActionException

/** Every panel created so far, used to find adjacent panels. */
var panelsList: List[Panel] = Nil

/** A panel of the game map. Each new panel registers itself in panelsList.
 *
 * A panel can only receive the Move and Meteor actions; every other action fails.
 *
 * @param x The x coordinate of the panel.
 * @param y The y coordinate of the panel.
 * @param initialUnits The units located in the panel at the start.
 */
class Panel(val x: Int, val y: Int, val initialUnits: List[UnitsCommon]) extends PanelContract {
  private var currentUnits: List[UnitsCommon] = initialUnits

  panelsList = this :: panelsList

  override def units: List[UnitsCommon] = currentUnits

  override def addUnit(unit: UnitsCommon): Unit =
    if !currentUnits.contains(unit) then
      currentUnits = currentUnits :+ unit

  override def removeUnit(unit: UnitsCommon): Unit =
    currentUnits = currentUnits.filterNot(_ == unit)
  
  override def nearbyPanels(): List[Panel] = {
    var nearbyPanelsList: List[Panel] = Nil
    for (p <- panelsList) {
      val xPanelsList: Int = p.x
      val yPanelsList: Int = p.y
      if Math.sqrt(Math.pow(xPanelsList - x, 2) + Math.pow(yPanelsList - y, 2)) == 1 then
        nearbyPanelsList = p :: nearbyPanelsList
    }
    nearbyPanelsList
  }

  // Target, a unit can only move here from an adjacent panel
  override def receivesMove(unit: UnitsCommon): Boolean =
    val origin = nearbyPanels().find(panel => panel.units.contains(unit))
    if (origin.isDefined) {
      origin.get.removeUnit(unit)
      addUnit(unit)
      true
    } 
    else {
      throw new InvalidActionException(s"The unit ${unit.name} is unable to move to panel ($x, $y) since that panel is not adjacent")
    }

  // Target, Meteor damages every unit in the panel that is not defeated
  override def receivesMeteor(source: Source): Boolean = {
    for (unit <- units) {
      if (unit.health > 0) {
        unit.takeDamage(source.magicDamage)
      }
    }
    true
  }

  // Target, actions a panel cannot receive
  override def receivesAttack(source: Source): Boolean = false
  override def receivesEquipWeapon(character: Character): Boolean = false
  override def receivesConsumePotion(character: Character): Boolean = false
  override def receivesThunder(source: Source): Boolean = false

  override def receivesPurify(source: Source): Boolean = {
    throw new InvalidActionException(s"Purify cannot be applied to the panel at ($x, $y). This effect is restricted to enemy targets.")
  }

  override def receivesHeal(source: Source): Boolean = {
    throw new InvalidActionException(s"Heal cannot be applied to the panel at ($x, $y). This effect is restricted to characters.")
  }

}


