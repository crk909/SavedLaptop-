name := "akka-scala-seed"

version := "1.0"

scalaVersion := "2.13.10"

lazy val akkaVersion = "2.6.13"

// Run in a separate JVM, to make sure sbt waits until all threads have
// finished before returning.
// If you want to keep the application running while executing other
// sbt tasks, consider https://github.com/spray/sbt-revolver/
fork := true

libraryDependencies +="com.typesafe.akka" %% "akka-actor-typed" % akkaVersion
