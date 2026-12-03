package cl.uchile.dcc
package model.actions

/** Base abstract class for spell actions cast by magic-capable characters.
  *
  * @constructor Creates a magic action with the specified spell name.
  * @param actionName The name of the spell.
  */
abstract class AbstractMagicAction(actionName: String)
    extends AbstractAction(actionName)
    with MagicAction
