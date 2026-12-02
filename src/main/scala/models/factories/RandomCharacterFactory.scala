package cl.uchile.dcc.models.factories

import cl.uchile.dcc.models.units.*
import scala.util.Random

/** Creates random character classes and delegates resource creation to a weapon and potion factory.
  * @param items factory used to create character equipment and consumables
  * @param random source used to select classes and initial statistics
  */
class RandomCharacterFactory(
    private val items: WeaponPotionFactory = new RandomWeaponPotionFactory(),
    private val random: Random = new Random()
) extends CharacterFactory:
  private var sequence = 0

  /** Creates a random playable class and provisions its starting resources.
    * @return a character with compatible equipment and usable potions
    */
  override def createCharacter(): Character =
    sequence += 1
    val name = s"Hero-$sequence"
    val hp = random.between(80, 121)
    val defense = random.between(5, 21)
    val weight = random.between(5, 16)
    val character: Character = random.nextInt(5) match
      case 0 => new Knight(name, hp, defense, weight)
      case 1 => new Archer(name, hp, defense, weight)
      case 2 => new Thief(name, hp, defense, weight)
      case 3 => new BlackMagician(name, hp, defense, weight, random.between(40, 101))
      case _ => new WhiteMagician(name, hp, defense, weight, random.between(40, 101))
    character.equip(items.createWeapon(character))
    character.inventory = List.fill(random.between(1, 4))(items.createPotion(character))
    character
