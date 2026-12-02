package cl.uchile.dcc

import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.models.factories.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.units.*
import munit.FunSuite
import scala.util.Random

/** Tests the factory clients and the randomly initialized battle setup. */
class FactoriesTest extends FunSuite:
  test("weapon and potion factory creates owned, valid equipment and every potion type"):
    val factory = new RandomWeaponPotionFactory(new Random(41))
    val characterFactory = new RandomCharacterFactory(factory, new Random(73))
    val characters = List.fill(80)(characterFactory.createCharacter())
    val createdWeapons = characters.flatMap(_.equippedWeapon)
    val potions = characters.flatMap(_.inventory)

    assertEquals(createdWeapons.size, characters.size)
    assert(createdWeapons.forall(weapon => weapon.owner != null && weapon.owner.canEquip(weapon)))
    assert(createdWeapons.forall(weapon => weapon.owner.equippedWeapon.contains(weapon)))
    assert(WeaponKind.values.forall(kind => createdWeapons.exists(_.kind == kind)))
    assert(potions.nonEmpty)
    assert(characters.forall(character => character.inventory.forall(_.canUse(character))))
    assert(PotionKind.values.forall(kind => potions.exists(_.kind == kind)))

  test("character factory creates all five playable classes with starting resources"):
    val factory = new RandomCharacterFactory(
      new RandomWeaponPotionFactory(new Random(19)),
      new Random(23)
    )
    val characters = List.fill(100)(factory.createCharacter())

    val roles = characters.map(_.role).toSet
    assert(roles.contains(UnitRole.Knight))
    assert(roles.contains(UnitRole.Archer))
    assert(roles.contains(UnitRole.Thief))
    assert(roles.contains(UnitRole.BlackMagician))
    assert(roles.contains(UnitRole.WhiteMagician))
    assert(characters.forall(character => character.hp > 0 && character.equippedWeapon.isDefined && character.inventory.nonEmpty))
    assert(characters.filter(_.canUseMagic).forall(_.maxManaValue > 0))

  test("enemy factory creates enemies with valid randomized combat statistics"):
    val factory = new RandomEnemyFactory(new Random(5))
    val enemies = List.fill(30)(factory.createEnemy())

    assert(enemies.forall(enemy => enemy.hp > 0 && enemy.attack > 0 && enemy.defense >= 5 && enemy.weight >= 8))
    assertEquals(enemies.map(_.name).distinct.size, enemies.size)

  test("controller initializes opposing random teams and starts a turn"):
    val characters = new RandomCharacterFactory(
      new RandomWeaponPotionFactory(new Random(101)),
      new Random(102)
    )
    val enemies = new RandomEnemyFactory(new Random(103))
    val controller = new GameController(characters, enemies)

    val (heroes, foes) = controller.initializeRandomGame(4)

    assertEquals(heroes.playerUnits.size, 4)
    assertEquals(foes.playerUnits.size, 4)
    assert(heroes.playerUnits.forall(_.role != UnitRole.Enemy))
    assert(foes.playerUnits.forall(_.role == UnitRole.Enemy))
    assert(controller.getCurrentUnit.isDefined)
    assertEquals(controller.getGameOverMessage, None)

  test("controller rejects an empty random battle"):
    val controller = new GameController()
    intercept[IllegalArgumentException](controller.initializeRandomGame(0))
