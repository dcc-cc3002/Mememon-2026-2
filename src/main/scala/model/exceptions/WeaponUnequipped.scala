package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a character attempts to attack or cast a spell without a weapon equipped.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message indicating that no weapon is currently equipped.
 */
class WeaponUnequipped(message:String) extends Exception(message)
