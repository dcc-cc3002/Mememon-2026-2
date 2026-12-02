package cl.uchile.dcc
package model.map

import cl.uchile.dcc.model.entities.Entity
import cl.uchile.dcc.model.entities.characters.characterTypes.{Archer, BlackWizard, Knight, Thief, WhiteWizard}
import cl.uchile.dcc.model.entities.enemy.Enemy
import cl.uchile.dcc.model.exceptions.{InvalidInput, InvalidPanelToMove}
import cl.uchile.dcc.model.interactions.Target

import scala.collection.mutable.ListBuffer

class Panel(val x: Int, val y: Int) extends Target:
  private val EntityList : ListBuffer[Entity] = ListBuffer.empty
  
  var North : Option[Panel] = None
  var South : Option[Panel] = None
  var East : Option[Panel] = None
  var West : Option[Panel] = None

  def addEntity(entity:Entity) : Unit = EntityList+=entity
  def removeEntity(entity:Entity) : Unit = EntityList-=entity
  
  def ShowEntities : List[Entity] = EntityList.toList

  def unequipWeapon(): Unit = throw new InvalidInput("Panel doesn't have a weapon")

  def receiveDamageFromKnight(source: Knight): Unit = throw new InvalidInput(s"A panel cannot receive Damage")
  def receiveDamageFromThief(source: Thief): Unit = throw new InvalidInput(s"A panel cannot receive Damage")
  def receiveDamageFromArcher(source: Archer): Unit = throw new InvalidInput(s"A panel cannot receive Damage")
  def receiveDamageFromWW(source: WhiteWizard): Unit = throw new InvalidInput(s"A panel cannot receive Damage")
  def receiveDamageFromBW(source: BlackWizard): Unit = throw new InvalidInput(s"A panel cannot receive Damage")
  def receiveDamageFromEnemy(source: Enemy): Unit = throw new InvalidInput(s"A panel cannot receive Damage")

  def equipWeaponToArcher(source: Archer): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with a panel")
  def equipWeaponToKnight(source: Knight): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with a panel")
  def equipWeaponToThief(source: Thief): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with a panel")
  def equipWeaponToWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with a panel")
  def equipWeaponToBW(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be equipped with a panel")

  def usePotionOnArcher(source: Archer): Unit = throw new InvalidInput(s"${source.Name} cannot use a panel")
  def usePotionOnThief(source: Thief): Unit = throw new InvalidInput(s"${source.Name} cannot use a panel")
  def usePotionOnKnight(source: Knight): Unit = throw new InvalidInput(s"${source.Name} cannot use a panel")
  def usePotionOnWW(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot use a panel")
  def usePotionOnBW(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot use a panel")

  def receiveHeal(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be healed with a Panel")
  def receivePurification(source: WhiteWizard): Unit = throw new InvalidInput(s"${source.Name} cannot be purified with a Panel")
  def receiveMeteorite(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot receive Meteorite with a Panel")
  def receiveThunder(source: BlackWizard): Unit = throw new InvalidInput(s"${source.Name} cannot receive Thunder whit a Panel")

  def executeMovement(source: BlackWizard): Unit = this.move(source)
  def executeMovement(source: WhiteWizard): Unit = this.move(source)
  def executeMovement(source: Archer): Unit = this.move(source)
  def executeMovement(source: Thief): Unit = this.move(source)
  def executeMovement(source: Knight): Unit = this.move(source)
  def executeMovement(source: Enemy): Unit = this.move(source)

  private def move(source:Entity):Unit = {
    source.CurrentPosition match{
      case Some(originalPanel) =>
        if originalPanel.North!=this && originalPanel.South!=this && originalPanel.East!=this && originalPanel.West!=this then
          throw new InvalidPanelToMove(s"${source.Name} cannot be moved into this position")
        else
          originalPanel.removeEntity(source)
          this.addEntity(source)
          source.CurrentPosition = Some(this)
      case None =>
        throw new InvalidPanelToMove(s"${source.Name} doesn't have a position")
    }
  }