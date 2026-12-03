package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a magic character lacks sufficient mana to cast a spell.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message indicating the mana deficit.
 */
class NotEnoughMana(message:String) extends Exception(message)
