# sandbox-scalatest-ic

Minimal repro SBT project for Scala 3.7.1 + ScalaTest 3.2.19 + ScalaMock 7.4.1.

## How to run

```bash
sbt clean
sbt test
```

Or step-by-step to exercise incremental compilation:

```bash
sbt
> Test / compile
> testOnly com.zuchos.sandbox.SandboxTest

change something in `src/test/scala/com/zuchos/sandbox/SandboxTest.scala`
e.g. change printlnf content
> testOnly com.zuchos.sandbox.SandboxTest 

should fail with 

[info] com.zuchos.sandbox.SandboxTest *** ABORTED ***
[info]   java.lang.AbstractMethodError: Receiver class com.zuchos.sandbox.SandboxTest$$anon$1 does not define or inherit an implementation of the resolved method 'abstract com.zuchos.sandbox.BaseTest com$zuchos$sandbox$BaseTest$Fixture$$$outer()' of interface com.zuchos.sandbox.BaseTest$Fixture.

```
