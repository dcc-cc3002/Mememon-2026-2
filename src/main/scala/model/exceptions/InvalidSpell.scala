package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a spell is cast on an invalid target or by an unauthorized caster.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message explaining why the spell invocation failed.
 */
class InvalidSpell(message:String) extends Exception(message)
