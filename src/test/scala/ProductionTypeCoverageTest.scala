package cl.uchile.dcc

import cl.uchile.dcc.battle.TurnScheduler
import cl.uchile.dcc.controller.GameController
import cl.uchile.dcc.models.actions.*
import cl.uchile.dcc.models.board.Panel
import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.units.*
import munit.FunSuite

/** Focused tests ensuring each production model type has direct coverage. */
class ProductionTypeCoverageTest extends FunSuite:
  test("Action contract exposes identifiers and names"):
    val action: Action = new AttackAction()
    assertEquals(action.id, "attack")
    assertEquals(action.name, "attack")

  test("AttackAction dispatches a character attack"):
    val knight = new Knight("knight", 100, 5, 10)
    knight.equippedWeapon = Some(new Sword("sword", 20, 2, knight))
    val enemy = new Enemy("enemy", 100, 5, 10, 10)
    assert(knight.doAction(new AttackAction(), enemy))
    assertEquals(enemy.hp, 85)

  test("MoveAction dispatches movement to an adjacent panel"):
    val origin = new Panel(0, 0)
    val destination = new Panel(1, 0)
    origin.addAdjacent(destination)
    val knight = new Knight("knight", 100, 5, 10)
    origin.addUnit(knight)
    assert(knight.doAction(new MoveAction(), destination))
    assertEquals(knight.currentPanel, Some(destination))

  test("EquipAction equips the selected weapon target"):
    val knight = new Knight("knight", 100, 5, 10)
    val sword = new Sword("sword", 20, 2, knight)
    assert(knight.doAction(new EquipAction(Some(sword)), sword))
    assertEquals(knight.equippedWeapon, Some(sword))

  test("UsePotionAction consumes its selected potion target"):
    val knight = new Knight("knight", 100, 5, 10)
    knight.hp = 50
    val potion = new HealthPotion("health")
    knight.inventory = List(potion)
    assert(knight.doAction(new UsePotionAction(Some(potion)), potion))
    assertEquals(knight.hp, 70)

  test("SpellAction base calculates common spell effects"):
    val mage = new BlackMagician("mage", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 2, mage, 20))
    val spell = new SpellAction(1, SpellSchool.Dark):
      override def id: String = "probe"
      override protected def applyTo(source: MagicianCharacter, target: Target): Boolean = false
    assertEquals(spell.magicDamage(mage), 20)
    assertEquals(spell.healAmount(mage), 25)
    assertEquals(spell.damage(mage, 100), 25)

  test("HealAction heals a character and consumes mana"):
    val mage = new WhiteMagician("mage", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 2, mage, 8))
    val ally = new Knight("ally", 100, 5, 10)
    ally.hp = 40
    assert(mage.doAction(new HealAction(), ally))
    assertEquals(ally.hp, 62)
    assertEquals(mage.mana, 35)

  test("PurifyAction damages an enemy and consumes mana"):
    val mage = new WhiteMagician("mage", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 2, mage, 10))
    val enemy = new Enemy("enemy", 100, 5, 10, 10)
    assert(mage.doAction(new PurifyAction(), enemy))
    assertEquals(enemy.hp, 80)
    assertEquals(mage.mana, 25)

  test("ThunderAction damages one enemy and consumes mana"):
    val mage = new BlackMagician("mage", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 2, mage, 10))
    val enemy = new Enemy("enemy", 100, 5, 10, 10)
    assert(mage.doAction(new ThunderAction(), enemy))
    assertEquals(enemy.hp, 90)
    assertEquals(mage.mana, 30)

  test("MeteoriteAction damages every unit in its target panel"):
    val mage = new BlackMagician("mage", 100, 5, 10, 100)
    mage.equippedWeapon = Some(new MagicStaff("staff", 1, 2, mage, 10))
    val panel = new Panel(0, 0)
    val enemy = new Enemy("enemy", 100, 5, 10, 10)
    panel.addUnit(enemy)
    assert(mage.doAction(new MeteoriteAction(), panel))
    assertEquals(enemy.hp, 90)

  test("Spell interface dispatches its cast to the mage"):
    val spell: Spell = new ThunderAction()
    val mage = new BlackMagician("mage", 100, 5, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 2, mage, 10))
    val enemy = new Enemy("enemy", 100, 5, 10, 10)
    assert(spell.executeFromMage(mage, enemy))

  test("SpellSchool contains light and dark schools"):
    assertEquals(SpellSchool.values.toList, List(SpellSchool.Light, SpellSchool.Dark))

  test("Source contract provides action lookup and execution"):
    val source: Source = new Knight("knight", 100, 5, 10)
    assertEquals(source.getAction("move").map(_.name), Some("move"))
    assert(source.availableActions.nonEmpty)

  test("Target contract safely rejects unsupported interactions"):
    val target: Target = new Target {}
    val knight = new Knight("knight", 100, 5, 10)
    assert(!target.receiveAttackFromCharacter(new AttackAction(), knight))
    assert(!target.receivePotion(new UsePotionAction(), knight))

  test("Panel stores coordinates, units, and adjacency"):
    val panel = new Panel(2, 3)
    val adjacent = new Panel(3, 3)
    val knight = new Knight("knight", 100, 5, 10)
    panel.addAdjacent(adjacent)
    panel.addUnit(knight)
    assertEquals((panel.x, panel.y), (2, 3))
    assert(panel.isAdjacentTo(adjacent))
    assert(panel.units.contains(knight))

  test("Panel rejects invalid movement and avoids duplicate entries"):
    val origin = new Panel(0, 0)
    val adjacent = new Panel(1, 0)
    origin.addAdjacent(adjacent)
    origin.addAdjacent(adjacent)
    val enemy = new Enemy("enemy", 50, 5, 10, 10)
    origin.addUnit(enemy)
    origin.addUnit(enemy)
    assertEquals(origin.units.size, 1)

    val deadCharacter = new Knight("dead", 0, 5, 10)
    intercept[IllegalArgumentException](adjacent.receiveMoveFromCharacter(new MoveAction(), deadCharacter))
    val unplacedCharacter = new Knight("unplaced", 50, 5, 10)
    intercept[IllegalArgumentException](adjacent.receiveMoveFromCharacter(new MoveAction(), unplacedCharacter))
    val deadEnemy = new Enemy("dead enemy", 0, 5, 10, 10)
    intercept[IllegalArgumentException](adjacent.receiveMoveFromEnemy(new MoveAction(), deadEnemy))
    val unplacedEnemy = new Enemy("unplaced enemy", 50, 5, 10, 10)
    intercept[IllegalArgumentException](adjacent.receiveMoveFromEnemy(new MoveAction(), unplacedEnemy))
    val distant = new Panel(4, 0)
    intercept[IllegalArgumentException](distant.receiveMoveFromEnemy(new MoveAction(), enemy))

  test("Player tracks a roster and detects defeat"):
    val knight = new Knight("knight", 100, 5, 10)
    val enemy = new Enemy("enemy", 50, 5, 10, 10)
    val player = new Player(List(knight, enemy))
    assert(!player.isDefeated)
    knight.hp = 0
    enemy.hp = 0
    assert(player.isDefeated)

  test("Entity contract exposes common battle state"):
    val entity: Entity = new Enemy("enemy", 50, 5, 10, 10)
    assertEquals(entity.name, "enemy")
    assertEquals(entity.maxHp, 50)
    assertEquals(entity.maxActionBar, 10.0)

  test("Character contract supports inventory and equipment"):
    val character: Character = new Knight("knight", 100, 5, 10)
    val sword = new Sword("sword", 20, 2, character)
    assert(character.canEquip(sword))
    assert(character.equip(sword))
    assertEquals(character.equippedWeapon, Some(sword))

  test("MagicianCharacter contract exposes mana and school rules"):
    val mage: MagicianCharacter = new BlackMagician("mage", 100, 5, 10, 50)
    assertEquals(mage.mana, 50)
    assert(mage.canCast(new ThunderAction()))
    assert(!mage.canCast(new HealAction()))

  test("Archer class accepts a bow"):
    val unit = new Archer("archer", 80, 4, 8)
    assert(unit.canEquip(new Bow("bow", 10, 4, unit)))
    assertEquals(unit.role, UnitRole.Archer)

  test("Knight class accepts a sword"):
    val unit = new Knight("knight", 100, 10, 10)
    assert(unit.canEquip(new Sword("sword", 12, 5, unit)))
    assertEquals(unit.role, UnitRole.Knight)

  test("Thief class accepts a dagger"):
    val unit = new Thief("thief", 75, 3, 7)
    assert(unit.canEquip(new Dagger("dagger", 8, 2, unit)))
    assertEquals(unit.role, UnitRole.Thief)

  test("BlackMagician class accepts dark magic"):
    val unit = new BlackMagician("black", 70, 2, 6, 40)
    assert(unit.canCast(new MeteoriteAction()))
    assertEquals(unit.role, UnitRole.BlackMagician)

  test("WhiteMagician class accepts light magic"):
    val unit = new WhiteMagician("white", 70, 2, 6, 40)
    assert(unit.canCast(new PurifyAction()))
    assertEquals(unit.role, UnitRole.WhiteMagician)

  test("Enemy class exposes physical attack"):
    val unit = new Enemy("enemy", 50, 4, 8, 12)
    assertEquals(unit.attack, 12)
    assertEquals(unit.role, UnitRole.Enemy)

  test("AbsCharacter provides shared character behavior"):
    val unit = new AbsCharacter("base", 100, 5, 10):
      override val role: UnitRole = UnitRole.Knight
      override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Sword)
    assertEquals(unit.maxHp, 100)
    assert(unit.availableActions.exists(_.id == "attack"))

  test("AbsCharacter rejects actions on defeated units and removes defeated characters from panels"):
    val attacker = new Enemy("attacker", 100, 0, 10, 20)
    val dead = new Knight("dead", 0, 0, 10)
    intercept[IllegalArgumentException](dead.receiveAttackFromEnemy(new AttackAction(), attacker))
    intercept[IllegalArgumentException](dead.receiveEquipFromCharacter(new EquipAction(), dead))

    val mage = new WhiteMagician("mage", 100, 0, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 1, mage, 10))
    intercept[IllegalArgumentException](dead.receiveHeal(new HealAction(), mage))
    intercept[IllegalArgumentException](dead.receiveThunder(new ThunderAction(), mage))
    intercept[IllegalArgumentException](dead.receivePotion(new UsePotionAction(), dead))

    val panel = new Panel(0, 0)
    val character = new Knight("target", 10, 0, 10)
    panel.addUnit(character)
    character.receiveAttackFromEnemy(new AttackAction(), attacker)
    assertEquals(character.currentPanel, None)

    val potionUser = new Knight("potion user", 50, 0, 10)
    assert(!potionUser.receivePotion(new UsePotionAction(), potionUser))

  test("AbsCharacter removes a character defeated by thunder from its panel"):
    val mage = new BlackMagician("mage", 100, 0, 10, 50)
    mage.equippedWeapon = Some(new Wand("wand", 1, 1, mage, 20))
    val panel = new Panel(0, 0)
    val character = new Knight("target", 10, 0, 10)
    panel.addUnit(character)

    character.receiveThunder(new ThunderAction(), mage)

    assertEquals(character.hp, 0)
    assertEquals(character.currentPanel, None)

  test("AbsMagicianCharacter provides shared mage behavior"):
    val unit = new AbsMagicianCharacter("mage", 100, 5, 10, 50):
      override val role: UnitRole = UnitRole.BlackMagician
      override val allowedWeapons: Set[WeaponKind] = Set(WeaponKind.Wand)
      override def canCast(spell: Spell): Boolean = spell.school == SpellSchool.Dark
    assertEquals(unit.maxMana, 50)
    assert(unit.availableActions.exists(_.id == "thunder"))

  test("EntityAttributes provides shared unit statistics and action validation"):
    val unit = new EntityAttributes("base", 30, 2, 7):
      override val role: UnitRole = UnitRole.Enemy
      override var currentPanel: Option[Panel] = None
      override def availableActions: List[Action] = Nil
      override protected def dispatchAction(action: Action, target: Target): Boolean = false
    assertEquals(unit.maxHp, 30)
    assertEquals(unit.maxActionBar, 7.0)

  test("EntityAttributes handles duplicate observers and unavailable actions"):
    val unit = new Enemy("enemy", 30, 2, 7, 5)
    var defeatNotifications = 0
    val observer = new EntityObserver:
      override def onEntityDefeated(entity: Entity): Unit = defeatNotifications += 1
    unit.addObserver(observer)
    unit.addObserver(observer)
    unit.removeObserver(observer)

    assert(!unit.doAction(new EquipAction(), new Knight("knight", 50, 2, 7)))
    unit.hp = 0
    assertEquals(defeatNotifications, 0)

  test("Bow class exposes its weapon category"):
    val owner = new Archer("archer", 80, 4, 8)
    val weapon = new Bow("bow", 10, 4, owner)
    assertEquals(weapon.kind, WeaponKind.Bow)

  test("Dagger class exposes its weapon category"):
    val owner = new Thief("thief", 75, 3, 7)
    val weapon = new Dagger("dagger", 8, 2, owner)
    assertEquals(weapon.kind, WeaponKind.Dagger)

  test("Sword class exposes its weapon category"):
    val owner = new Knight("knight", 100, 10, 10)
    val weapon = new Sword("sword", 12, 5, owner)
    assertEquals(weapon.kind, WeaponKind.Sword)

  test("Wand class exposes magical weapon values"):
    val owner = new BlackMagician("mage", 70, 2, 6, 40)
    val weapon = new Wand("wand", 3, 2, owner, 20)
    assertEquals(weapon.magicPoints, 20)
    assert(weapon.isMagical)

  test("MagicStaff class exposes magical weapon values"):
    val owner = new WhiteMagician("mage", 70, 2, 6, 40)
    val weapon = new MagicStaff("staff", 4, 3, owner, 25)
    assertEquals(weapon.magicPoints, 25)
    assert(weapon.isMagical)

  test("Armament contract exposes shared weapon attributes"):
    val owner = new Knight("knight", 100, 5, 10)
    val armament: Armament = new Sword("sword", 12, 5, owner)
    assertEquals(armament.weaponName, "sword")
    assertEquals(armament.owner, owner)

  test("Weapon contract is implemented by equippable targets"):
    val owner = new Knight("knight", 100, 5, 10)
    val weapon: Weapon = new Sword("sword", 12, 5, owner)
    assert(weapon.receiveEquipFromCharacter(new EquipAction(), owner))
    assertEquals(owner.equippedWeapon, Some(weapon))

  test("AbstractWeapon supplies common ordinary weapon behavior"):
    val owner = new Knight("knight", 100, 5, 10)
    val weapon: AbstractWeapon = new Sword("sword", 12, 5, owner)
    assert(!weapon.isMagical)
    assertEquals(weapon.magicPoints, 0)

  test("MagicWeapon supplies magical weapon behavior"):
    val owner = new BlackMagician("mage", 70, 2, 6, 40)
    val weapon: MagicWeapon = new Wand("wand", 3, 2, owner, 20)
    assert(weapon.isMagical)
    assertEquals(weapon.magicPoints, 20)

  test("WeaponKind contains all five categories"):
    assertEquals(WeaponKind.values.length, 5)

  test("UnitRole contains each playable and enemy role"):
    assertEquals(UnitRole.values.toSet, Set(
      UnitRole.Knight,
      UnitRole.Archer,
      UnitRole.Thief,
      UnitRole.BlackMagician,
      UnitRole.WhiteMagician,
      UnitRole.Enemy
    ))

  test("Effect contract is implemented by potions"):
    val effect: Effect = new HealthPotion("health")
    assertEquals(effect.name, "health")

  test("HealthPotion restores the specified share of maximum HP"):
    val knight = new Knight("knight", 100, 5, 10)
    knight.hp = 50
    new HealthPotion("health").applyTo(knight)
    assertEquals(knight.hp, 70)
    assertEquals(new HealthPotion("health").kind, PotionKind.Health)

  test("StrengthPotion increases defense"):
    val knight = new Knight("knight", 100, 20, 10)
    new StrengthPotion("strength").applyTo(knight)
    assertEquals(knight.defense, 23)
    assertEquals(new StrengthPotion("strength").kind, PotionKind.Fortitude)

  test("ManaPotion restores mana"):
    val mage = new WhiteMagician("mage", 100, 5, 10, 100)
    mage.mana = 20
    new ManaPotion("mana").applyTo(mage)
    assertEquals(mage.mana, 50)
    assertEquals(new ManaPotion("mana").kind, PotionKind.Mana)

  test("MagicStrengthPotion boosts the next spell"):
    val mage = new BlackMagician("mage", 100, 5, 10, 100)
    new MagicStrengthPotion("magic strength").applyTo(mage)
    assertEquals(mage.magicDamageMultiplier, 1.5)
    assertEquals(new MagicStrengthPotion("magic strength").kind, PotionKind.MagicStrength)

  test("Potion contract receives use interactions"):
    val knight = new Knight("knight", 100, 5, 10)
    knight.hp = 50
    val potion: Potion = new HealthPotion("health")
    knight.inventory = List(potion)
    assert(potion.receivePotion(new UsePotionAction(Some(potion)), knight))
    assertEquals(knight.hp, 70)

  test("MagicPotion restricts effects to magical characters"):
    val potion: MagicPotion = new ManaPotion("mana")
    assert(potion.canUse(new WhiteMagician("mage", 100, 5, 10, 20)))
    assert(!potion.canUse(new Knight("knight", 100, 5, 10)))

  test("GameController manages an added unit and current turn"):
    val controller = new GameController()
    val knight = new Knight("knight", 100, 5, 10)
    controller.addUnit(knight)
    controller.nextTurn()
    assertEquals(controller.getCurrentUnit, Some(knight))
    assert(controller.getAvailableActions(knight).nonEmpty)

  test("TurnScheduler can add, select, and remove a unit"):
    val scheduler = new TurnScheduler()
    val knight = new Knight("knight", 100, 5, 10)
    scheduler.addUnit(knight)
    scheduler.increaseActionBars(10.0)
    assertEquals(scheduler.getNextUnit, Some(knight))
    scheduler.removeUnit(knight)
    assertEquals(scheduler.getNextUnit, None)
