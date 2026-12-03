package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a magic character attempts to cast a spell using a non-magic weapon.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message explaining why the equipped weapon cannot channel spells.
 */
class InvalidWeaponToSpell(message:String) extends Exception(message)
