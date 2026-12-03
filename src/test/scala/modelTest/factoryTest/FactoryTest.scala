package cl.uchile.dcc
package modelTest.factoryTest

import model.entities.characters.characterTypes.*
import model.entities.enemy.Enemy
import model.factory.entityTypeFactory.*
import model.factory.potionFactory.*
import model.factory.weaponFactory.*
import model.items.potions.potionTypes.*
import model.items.weapons.weaponType.*

import munit.FunSuite

class FactoryTest extends FunSuite:
  test("Entity factories instantiate the expected entity types"):
    assert(new ArcherFactory().make().isInstanceOf[Archer])
    assert(new BlackWizardFactory().make().isInstanceOf[BlackWizard])
    assert(new KnightFactory().make().isInstanceOf[Knight])
    assert(new ThiefFactory().make().isInstanceOf[Thief])
    assert(new WhiteWizardFactory().make().isInstanceOf[WhiteWizard])
    assert(new EnemyFactory().make().isInstanceOf[Enemy])

  test("Potion factories instantiate the expected potion types"):
    assert(new HealingFactory().make().isInstanceOf[Healing])
    assert(new MagicStrengthFactory().make().isInstanceOf[MagicStrength])
    assert(new RestoreManaFactory().make().isInstanceOf[RestoreMana])
    assert(new StrengthFactory().make().isInstanceOf[Strength])

  test("Weapon factories instantiate the expected weapon types"):
    assert(new BowFactory().make().isInstanceOf[Bow])
    assert(new DaggerFactory().make().isInstanceOf[Dagger])
    assert(new StaffFactory().make().isInstanceOf[Staff])
    assert(new SwordFactory().make().isInstanceOf[Sword])
    assert(new WandFactory().make().isInstanceOf[Wand])
