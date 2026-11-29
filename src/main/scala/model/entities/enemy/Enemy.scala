package cl.uchile.dcc
package model.entities.enemy

import model.entities.AbstractEntity

class Enemy(protected var _Attack:Int, InitialHP:Int, InitialDefense:Int, InitialWeight:Int ) extends AbstractEntity("Enemy",InitialHP,InitialDefense,InitialWeight):
  def Attack : Int = _Attack

