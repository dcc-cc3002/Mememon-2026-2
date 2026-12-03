package cl.uchile.dcc
package model.factories

import model.units.{Archer, BlackWizard, Thief}

class WeaponFactoryTest extends munit.FunSuite:
  var thief: Option[Thief] = None
  var archer: Option[Archer] = None
  var wizard: Option[BlackWizard] = None

  override def beforeEach(context: BeforeEach): Unit = {
    thief = Some(new Thief("Diego", 100, 10, 30, None, Nil))
    archer = Some(new Archer("Pedro", 100, 10, 30, None, Nil))
    wizard = Some(new BlackWizard("Merlin", 100, 10, 30, None, Nil, 100))
  }

  // Partition tests
  test("SwordFactory creates swords with its default values"):
    val sword = new SwordFactory().make()
    assertEquals(sword.name, "Sword")
    assertEquals(sword.attack, 30)
    assertEquals(sword.weight, 10)
    assertEquals(sword.magicAttack, 0)
    assertEquals(sword.isEquippableBy(thief.get), true)
    assertEquals(sword.isEquippableBy(archer.get), true)
    assertEquals(sword.isEquippableBy(wizard.get), false)

  test("DaggerFactory creates daggers with its default values"):
    val dagger = new DaggerFactory().make()
    assertEquals(dagger.name, "Dagger")
    assertEquals(dagger.attack, 20)
    assertEquals(dagger.weight, 5)
    assertEquals(dagger.magicAttack, 0)
    assertEquals(dagger.isEquippableBy(thief.get), true)
    assertEquals(dagger.isEquippableBy(archer.get), false)
    assertEquals(dagger.isEquippableBy(wizard.get), true)

  test("BowFactory creates bows with its default values"):
    val bow = new BowFactory().make()
    assertEquals(bow.name, "Bow")
    assertEquals(bow.attack, 25)
    assertEquals(bow.weight, 8)
    assertEquals(bow.magicAttack, 0)
    assertEquals(bow.isEquippableBy(thief.get), false)
    assertEquals(bow.isEquippableBy(archer.get), true)
    assertEquals(bow.isEquippableBy(wizard.get), false)

  test("WandFactory creates wands with its default values"):
    val wand = new WandFactory().make()
    assertEquals(wand.name, "Wand")
    assertEquals(wand.attack, 5)
    assertEquals(wand.weight, 3)
    assertEquals(wand.magicAttack, 30)
    assertEquals(wand.canCastSpells, true)
    assertEquals(wand.isEquippableBy(thief.get), false)
    assertEquals(wand.isEquippableBy(archer.get), true)
    assertEquals(wand.isEquippableBy(wizard.get), true)

  test("StaffFactory creates staves with its default values"):
    val staff = new StaffFactory().make()
    assertEquals(staff.name, "Staff")
    assertEquals(staff.attack, 10)
    assertEquals(staff.weight, 6)
    assertEquals(staff.magicAttack, 40)
    assertEquals(staff.canCastSpells, true)
    assertEquals(staff.isEquippableBy(thief.get), false)
    assertEquals(staff.isEquippableBy(archer.get), false)
    assertEquals(staff.isEquippableBy(wizard.get), true)

  test("A common weapon created by a factory cannot cast spells"):
    assertEquals(new SwordFactory().make().canCastSpells, false)
    assertEquals(new DaggerFactory().make().canCastSpells, false)
    assertEquals(new BowFactory().make().canCastSpells, false)

  test("A weapon created by a factory has no owner"):
    assertEquals(new SwordFactory().make().owner, None)
    assertEquals(new StaffFactory().make().owner, None)

  test("Changing the values of a factory changes the next weapons it creates"):
    val factory = new SwordFactory()
    factory.name = "Excalibur mega poderosa"
    factory.attack = 50
    factory.weight = 15
    val sword = factory.make()
    assertEquals(sword.name, "Excalibur mega poderosa")
    assertEquals(sword.attack, 50)
    assertEquals(sword.weight, 15)

  test("Changing the magic attack of a factory changes the next magic weapons it creates"):
    val factory = new WandFactory()
    factory.magicAttack = 60
    assertEquals(factory.make().magicAttack, 60)

  // Edge case test
  test("A factory creates a new weapon every time"):
    val factory = new DaggerFactory()
    val first = factory.make()
    val second = factory.make()
    assertEquals(first eq second, false)