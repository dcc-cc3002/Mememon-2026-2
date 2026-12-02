package cl.uchile.dcc.models.factories

import cl.uchile.dcc.models.items.*
import cl.uchile.dcc.models.units.Character
import scala.util.Random

/** Random implementation of the weapon and potion factory.
  * @param random source used to select item kinds and statistics
  */
class RandomWeaponPotionFactory(private val random: Random = new Random()) extends WeaponPotionFactory:
  /** Creates a weapon from the owner's allowed categories and assigns random statistics.
    * @param owner character that receives the weapon
    * @return a compatible weapon owned by `owner`
    */
  override def createWeapon(owner: Character): Weapon =
    require(owner != null, "A weapon must have an owner.")
    val kind = owner.allowedWeapons.toVector(random.nextInt(owner.allowedWeapons.size))
    val name = kind.toString
    val attack = random.between(10, 31)
    val weight = random.between(1, 11)
    kind match
      case WeaponKind.Sword => new Sword(name, attack, weight, owner)
      case WeaponKind.Dagger => new Dagger(name, attack, weight, owner)
      case WeaponKind.Bow => new Bow(name, attack, weight, owner)
      case WeaponKind.Wand => new Wand(name, attack, weight, owner, random.between(10, 31))
      case WeaponKind.MagicStaff => new MagicStaff(name, attack, weight, owner, random.between(10, 31))

  /** Creates a random potion from the categories available to the intended user.
    * @param character intended user of the potion
    * @return a potion the character can consume
    */
  override def createPotion(character: Character): Potion =
    require(character != null, "A potion must have an intended user.")
    random.nextInt(if character.canUseMagic then 4 else 2) match
      case 0 => new HealthPotion("Health")
      case 1 => new StrengthPotion("Fortitude")
      case 2 => new ManaPotion("Mana")
      case _ => new MagicStrengthPotion("Magic Strength")
