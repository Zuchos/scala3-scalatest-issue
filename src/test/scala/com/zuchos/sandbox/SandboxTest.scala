package com.zuchos.sandbox

class SandboxTest extends BaseTest {
  "SandboxTest" should {
    "run a dummy test" in new MyFixture {
      (service.doIt(_: String)).expects(*).returning(2).once()
      println("Running a test 123 123")
      service.doIt("12312") shouldBe 2
    }
  }

  trait MyFixture extends Fixture {
    // uncomment to override, then it works
    //override lazy val service: Service = mock[Service]
  }
}
