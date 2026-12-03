package cl.uchile.dcc
package modelTest.actionsTest.itemActionTest

import model.actions.actionTypes.{Attack, ConsumePotion, EquipWeapon, Thunder}
import model.entities.characters.characterTypes.{BlackWizard, WhiteWizard}
import model.items.potions.potionTypes.{Healing, MagicStrength, RestoreMana}
import model.items.weapons.weaponType.{Bow, Wand}

import munit.FunSuite

class ConsumePotionTest extends FunSuite:
  val consumePotion = new ConsumePotion
  val healingPotion = new Healing
  val manaPotion = new RestoreMana
  val magicStrengthPotion = new MagicStrength
  val attack = new Attack
  val thunder = new Thunder
  val equipWeapon = new EquipWeapon
  var wwCharacter: WhiteWizard = null
  var bwCharacter: BlackWizard = null

  override def beforeEach(context: BeforeEach): Unit =
    wwCharacter = new WhiteWizard(100, 0, 100, 100)
    bwCharacter = new BlackWizard(100, 0, 100, 50)

  test("ConsumePotion init works"):
    assertEquals(consumePotion.name, "ConsumePotion")

  test("Healing Potion works and removes item from inventory if present"):
    val bow = new Bow(50, 10, Some(wwCharacter))
    bwCharacter.addToInventory(healingPotion)
    wwCharacter.doAction(equipWeapon, bow)
    wwCharacter.doAction(attack, bwCharacter)
    bwCharacter.doAction(consumePotion, healingPotion)
    assertEquals(bwCharacter.hp, 70)
    assert(!bwCharacter.inventory.contains(healingPotion))

  test("ManaPotion works"):
    val wand = new Wand(50, 10, Some(bwCharacter), 50)
    bwCharacter.doAction(equipWeapon, wand)
    bwCharacter.doAction(thunder, wwCharacter)
    bwCharacter.doAction(consumePotion, manaPotion)
    assertEquals(bwCharacter.mana, 45)
    wwCharacter.doAction(consumePotion, manaPotion)
    assertEquals(wwCharacter.mana, 100)

