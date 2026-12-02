package cl.uchile.dcc

import cl.uchile.dcc.battle.TurnScheduler
import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.*
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.units.*
import munit.FunSuite

class CoverageMechanicsTest extends FunSuite:
  test("Archer accepts bows"):
    val unit = new Archer("archer", 80, 4, 8)
    val weapon = new Bow("bow", 10, 4, unit)
    assert(unit.canEquip(weapon))

  test("Thief accepts daggers"):
    val unit = new Thief("thief", 75, 3, 7)
    val weapon = new Dagger("dagger", 8, 2, unit)
    assert(unit.canEquip(weapon))

  test("Knight accepts swords"):
    val unit = new Knight("knight", 100, 10, 10)
    val weapon = new Sword("sword", 12, 5, unit)
    assert(unit.canEquip(weapon))

  test("BlackMagician accepts dark spells and magical weapons"):
    val unit = new BlackMagician("black", 70, 2, 6, 40)
    val weapon = new Wand("wand", 3, 2, unit, 20)
    assert(unit.canEquip(weapon))
    assert(unit.canCast(new ThunderAction()))

  test("WhiteMagician accepts light spells and magical weapons"):
    val unit = new WhiteMagician("white", 70, 2, 6, 40)
    val weapon = new MagicStaff("staff", 4, 3, unit, 25)
    assert(unit.canEquip(weapon))
    assert(unit.canCast(new HealAction()))

  test("Enemy exposes its attack value"):
    val unit = new Enemy("enemy", 50, 4, 8, 12)
    assertEquals(unit.attack, 12)

  test("Player can track characters and enemies and detects defeat"):
    val knight = new Knight("knight", 100, 10, 10)
    val enemy = new Enemy("enemy", 50, 4, 8, 12)
    val player = new Player(List(knight, enemy))

    assert(!player.isDefeated)
    knight.hp = 0
    enemy.hp = 0
    assert(player.isDefeated)

  test("all eight action types expose stable names"):
    val actions: List[Action] = List(
      new AttackAction(), new MoveAction(), new EquipAction(), new UsePotionAction(),
      new ThunderAction(), new MeteoriteAction(), new HealAction(), new PurifyAction()
    )
    assertEquals(actions.map(_.name), List("attack", "move", "equip", "potion", "thunder", "meteorite", "heal", "purify"))

  test("Bow exposes its non-magical weapon values"):
    val owner = new Archer("archer", 80, 4, 8)
    val weapon = new Bow("bow", 10, 4, owner)
    assertEquals(weapon.attackPoints, 10)
    assertEquals(weapon.weaponWeight, 4)
    assert(!weapon.isMagical)

  test("Dagger exposes its non-magical weapon values"):
    val owner = new Thief("thief", 75, 3, 7)
    val weapon = new Dagger("dagger", 8, 2, owner)
    assertEquals(weapon.attackPoints, 8)
    assert(!weapon.isMagical)

  test("Sword exposes its non-magical weapon values"):
    val owner = new Knight("knight", 100, 10, 10)
    val weapon = new Sword("sword", 12, 5, owner)
    assertEquals(weapon.attackPoints, 12)
    assert(!weapon.isMagical)

  test("Wand exposes its magical weapon values"):
    val owner = new BlackMagician("black", 70, 2, 6, 40)
    val weapon = new Wand("wand", 3, 2, owner, 20)
    assertEquals(weapon.magicPoints, 20)
    assert(weapon.isMagical)

  test("MagicStaff exposes its magical weapon values"):
    val owner = new WhiteMagician("white", 70, 2, 6, 40)
    val weapon = new MagicStaff("staff", 4, 3, owner, 25)
    assertEquals(weapon.magicPoints, 25)
    assert(weapon.isMagical)

  test("all standard unit and weapon types expose their expected categories"):
    val archer = new Archer("archer", 80, 4, 8)
    val thief = new Thief("thief", 75, 3, 7)
    val knight = new Knight("knight", 100, 10, 10)
    val black = new BlackMagician("black", 70, 2, 6, 40)
    val white = new WhiteMagician("white", 70, 2, 6, 40)
    val bow = new Bow("bow", 10, 4, archer)
    val dagger = new Dagger("dagger", 8, 2, thief)
    val sword = new Sword("sword", 12, 5, knight)
    val wand = new Wand("wand", 3, 2, black, 20)
    val staff = new MagicStaff("staff", 4, 3, white, 25)

    assert(archer.canEquip(bow))
    assert(thief.canEquip(dagger))
    assert(knight.canEquip(sword))
    assert(black.canEquip(wand))
    assert(white.canEquip(staff))
    assertEquals(archer.weaponInventory, List(bow))
    assertEquals(bow.kind, WeaponKind.Bow)
    assertEquals(dagger.kind, WeaponKind.Dagger)
    assertEquals(sword.kind, WeaponKind.Sword)
    assertEquals(wand.kind, WeaponKind.Wand)
    assertEquals(staff.kind, WeaponKind.MagicStaff)
    assert(!sword.isMagical)
    assertEquals(sword.magicPoints, 0)
    assert(wand.isMagical)
    assertEquals(wand.magicPoints, 20)

  test("player defeat status follows the living roster"):
    val knight = new Knight("knight", 100, 5, 10)
    val player = new Player(List(knight))
    assert(!player.isDefeated)
    knight.hp = 0
    assert(player.isDefeated)
    assert(new Player().isDefeated)

  test("default targets reject interactions they do not implement"):
    val target = new Target {}
    val knight = new Knight("knight", 100, 5, 10)
    val enemy = new Enemy("enemy", 100, 4, 8, 10)
    val mage = new WhiteMagician("mage", 100, 4, 8, 50)
    val attack = new AttackAction()
    val equip = new EquipAction()
    assert(!target.receiveAttackFromCharacter(attack, knight))
    assert(!target.receiveAttackFromEnemy(attack, enemy))
    assert(!target.receiveEquipFromCharacter(equip, knight))
    assert(!target.receiveEquipFromEnemy(equip, enemy))
    assert(!target.receiveHeal(new HealAction(), mage))
    assert(!target.receivePurify(new PurifyAction(), mage))
    assert(!target.receiveThunder(new ThunderAction(), mage))
    assert(!target.receiveMeteorite(new MeteoriteAction(), mage))
    assert(!target.receiveMoveFromCharacter(new MoveAction(), knight))
    assert(!target.receiveMoveFromEnemy(new MoveAction(), enemy))
    assert(!target.receivePotion(new UsePotionAction(), knight))

  test("potion target validates selection, inventory, and magical eligibility"):
    val knight = new Knight("knight", 20, 10, 8)
    knight.hp = 10
    val potion = new HealthPotion("health")
    assert(!potion.receivePotion(new UsePotionAction(), knight))
    knight.inventory = List(potion)
    assert(!potion.receivePotion(new UsePotionAction(Some(new HealthPotion("other"))), knight))
    assert(potion.receivePotion(new UsePotionAction(Some(potion)), knight))
    assertEquals(knight.hp, 14)
    assertEquals(knight.inventory, Nil)

    val magic = new ManaPotion("mana")
    knight.inventory = List(magic)
    assert(!magic.receivePotion(new UsePotionAction(Some(magic)), knight))
    assertEquals(knight.inventory, List(magic))

  test("character and enemy branches reject unsupported interactions and enforce living state"):
    val knight = new Knight("knight", 100, 5, 8)
    val other = new Knight("other", 100, 5, 8)
    val enemy = new Enemy("enemy", 100, 4, 8, 10)
    val mage = new WhiteMagician("mage", 100, 5, 8, 40)
    assert(!knight.receiveAttackFromCharacter(new AttackAction(), other))
    assert(!knight.receiveEquipFromEnemy(new EquipAction(), enemy))
    assert(!knight.receiveEquipFromCharacter(new EquipAction(), other))
    intercept[IllegalArgumentException](knight.receivePurify(new PurifyAction(), mage))
    assert(!enemy.receiveAttackFromEnemy(new AttackAction(), enemy))
    assert(!enemy.receiveEquipFromCharacter(new EquipAction(), knight))
    assert(!enemy.receiveEquipFromEnemy(new EquipAction(), enemy))
    intercept[IllegalArgumentException](enemy.receiveHeal(new HealAction(), mage))
    assert(!new UsePotionAction().executeByEnemy(enemy, knight))
    intercept[IllegalArgumentException](new Knight("dead", 0, 5, 8).doAction(new AttackAction(), enemy))

  test("panels add and remove units and enforce valid movement"):
    val from = new Panel(0, 0)
    val to = new Panel(1, 0)
    val knight = new Knight("knight", 100, 5, 8)
    from.addAdjacent(to)
    from.addUnit(knight)
    from.addUnit(knight)
    assert(from.isAdjacentTo(to))
    assertEquals(from.units.size, 1)
    val distant = new Panel(3, 0)
    intercept[IllegalArgumentException](distant.receiveMoveFromCharacter(new MoveAction(), knight))
    assert(to.receiveMoveFromCharacter(new MoveAction(), knight))
    assertEquals(knight.currentPanel, Some(to))
    assert(!from.units.contains(knight))
    val enemy = new Enemy("enemy", 100, 4, 8, 10)
    from.addUnit(enemy)
    assert(to.receiveMoveFromEnemy(new MoveAction(), enemy))
    assertEquals(enemy.currentPanel, Some(to))
    assert(new MoveAction(from).executeByEnemy(enemy, to))
    assertEquals(enemy.currentPanel, Some(from))
    to.removeUnit(enemy)
    assertEquals(enemy.currentPanel, None)

  test("controller ignores missing action ids and resets its scheduler"):
    val controller = new GameController()
    val knight = new Knight("knight", 100, 5, 8)
    controller.executeAction("missing", knight)
    controller.addUnit(knight)
    controller.nextTurn()
    assertEquals(controller.getCurrentUnit, Some(knight))
    controller.resetGame()
    assertEquals(controller.getCurrentUnit, None)
    assert(!new TurnScheduler().hasLivingUnits)

  test("scheduler ignores duplicate and unknown units and orders ready units by action-bar surplus"):
    val scheduler = new TurnScheduler()
    val first = new Knight("first", 100, 5, 3)
    val second = new Knight("second", 100, 5, 2)
    scheduler.addUnit(first)
    scheduler.addUnit(first)
    scheduler.addUnit(second)
    scheduler.increaseActionBars(3.0)
    assertEquals(scheduler.getReadyUnits.toList, List(second, first))
    scheduler.resetActionBar(new Knight("unregistered", 100, 5, 1))
    assertEquals(scheduler.getCurrentActionBar(first), 3.0)
    intercept[IllegalArgumentException](scheduler.addUnit(new Knight("zero", 100, 5, 0)))

  test("physical characters reject spells and manage weapons, healing, and potion rejection"):
    val knight = new Knight("knight", 100, 5, 8)
    val other = new Knight("other", 100, 5, 8)
    val enemy = new Enemy("enemy", 100, 4, 8, 10)
    val mage = new WhiteMagician("mage", 100, 5, 8, 40)
    val sword = new Sword("sword", 10, 4, knight)
    assertEquals(knight.maxManaValue, 0)
    knight.restoreMana(20)
    knight.boostNextSpell()
    assert(!knight.canUseMagic)
    intercept[IllegalArgumentException](knight.castSpell(new HealAction(), other))
    knight.equip(sword)
    val secondSword = new Sword("second", 12, 3, knight)
    knight.equip(secondSword)
    assertEquals(knight.weaponInventory, List(sword))
    knight.addWeaponToInventory(sword)
    assertEquals(knight.weaponInventory, List(sword))
    knight.receiveEquipFromCharacter(new EquipAction(), knight)
    assertEquals(knight.equippedWeapon, None)
    knight.hp = 50
    assert(knight.receiveHeal(new HealAction(), mage))
    assertEquals(knight.hp, 70)
    val potion = new HealthPotion("health")
    assert(!knight.receivePotion(new UsePotionAction(Some(potion)), knight))
    assert(!knight.receivePotion(new UsePotionAction(), other))
    knight.inventory = List(potion)
    assert(!knight.receivePotion(new UsePotionAction(Some(new HealthPotion("different"))), knight))
    assert(!knight.receivePotion(new UsePotionAction(Some(new ManaPotion("mana"))), knight))
    intercept[IllegalArgumentException](new Knight("dead", 0, 5, 8).equip(new Sword("dead sword", 2, 1, knight)))
    intercept[IllegalArgumentException](knight.equip(new Bow("wrong type", 2, 1, knight)))
    intercept[IllegalArgumentException](knight.equip(new Sword("not owned", 2, 1, other)))

  test("enemy receives thunder and purification and rejects invalid healing"):
    val mage = new BlackMagician("mage", 100, 5, 8, 100)
    val wand = new Wand("wand", 2, 2, mage, 100)
    mage.equip(wand)
    val enemy = new Enemy("enemy", 100, 4, 8, 10)
    assert(enemy.receiveThunder(new ThunderAction(), mage))
    assertEquals(enemy.hp, 0)
    intercept[IllegalArgumentException](enemy.receiveThunder(new ThunderAction(), mage))
    intercept[IllegalArgumentException](enemy.receivePurify(new PurifyAction(), mage))
    intercept[IllegalArgumentException](enemy.receiveHeal(new HealAction(), mage))

  test("actions reject enemy equipping and dead or unequipped attacks"):
    val enemy = new Enemy("enemy", 100, 4, 8, 10)
    val knight = new Knight("knight", 100, 5, 8)
    val attack = new AttackAction()
    intercept[IllegalArgumentException](attack.executeByCharacter(knight, enemy))
    intercept[IllegalArgumentException](attack.executeByEnemy(new Enemy("dead", 0, 4, 8, 10), knight))
    assert(!new EquipAction().executeByEnemy(enemy, knight))
    assert(!new SpellAction(1, SpellSchool.Light):
      override def id: String = "test"
      override protected def applyTo(mage: MagicianCharacter, target: Target): Boolean = false
    .executeByEnemy(enemy, knight))
