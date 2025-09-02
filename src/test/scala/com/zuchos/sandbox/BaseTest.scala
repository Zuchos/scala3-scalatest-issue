package com.zuchos.sandbox

import org.scalamock.scalatest.MockFactory
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpecLike

abstract class BaseTest extends AnyWordSpecLike with Matchers with MockFactory {
  trait Fixture {
    lazy val service: Service = mock[Service]
  }
}
