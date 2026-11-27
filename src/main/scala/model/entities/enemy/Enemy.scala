package cl.uchile.dcc
package model.entities.enemy

import model.entities.AbstractEntity

class Enemy(Name:String,protected var Attack:Int, InitialHP:Int, InitialDefense:Int, InitialWeight:Int ) extends AbstractEntity(Name,InitialHP,InitialDefense,InitialWeight)

