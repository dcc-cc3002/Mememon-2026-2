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
  def receiveMeteorite(source: BlackWizard): Unit = {
    if source.Mana < 50 then throw new NotEnoughMana(s"${source.Name} doesn't have enough Mana ")
    source.WeaponSlot match{
      case Some(w:MagicWeapon) =>
        for entity <- EntityList do entity.receiveDamageFromMeteorite(w.MagicDamage)
        source.discountMana(50)
      case Some(w) =>
        throw new InvalidWeaponToSpell(s"Cannot cast Meteorite with ${w.Name}")
      case _ =>
        throw new WeaponUnequipped("Cannot cast Meteorite without a MagicWeapon")
    }
  }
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
        if !originalPanel.North.contains(this) && !originalPanel.South.contains(this) && !originalPanel.East.contains(this) && !originalPanel.West.contains(this) then
          throw new InvalidPanelToMove(s"${source.Name} cannot be moved into this position")
        else
          originalPanel.removeEntity(source)
          this.addEntity(source)
          source.CurrentPosition = Some(this)
      case None =>
        throw new InvalidPanelToMove(s"${source.Name} doesn't have a position")
    }
  }