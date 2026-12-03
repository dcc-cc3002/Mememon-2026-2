package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a character attempts to equip a weapon disallowed for their class.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message explaining the weapon incompatibility.
 */
class InvalidWeapon(message:String) extends Exception(message)
