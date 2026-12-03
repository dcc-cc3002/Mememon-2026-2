package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a defeated unit attempts to perform or receive an action.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message explaining why the dead unit operation failed.
 */
class DeadUnitException(message:String) extends Exception(message)
