package cl.uchile.dcc
package model.factory

import model.entities.Entity

trait EntityFactory:
  def make(factory:EntityFactory): Entity