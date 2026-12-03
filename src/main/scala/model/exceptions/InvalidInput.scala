package cl.uchile.dcc
package model.exceptions

/** Exception thrown when an incompatible source, action, or target combination is executed.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message explaining the invalid interaction.
 */
class InvalidInput(message:String) extends Exception(message)
