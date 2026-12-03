package cl.uchile.dcc
package model.exceptions

/** Exception thrown when a unit attempts to move to a non-adjacent panel or invalid target.
 *
 * @constructor Creates a new exception with a descriptive error message.
 * @param message The detail message explaining why the movement is invalid.
 */
class InvalidPanelToMove(message:String) extends Exception(message)
