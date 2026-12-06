ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.10"

lazy val root = (project in file("."))
  .settings(
    name := "IJScala"
  )

libraryDependencies += "com.typesafe.akka" %% "akka-actor-typed" % "2.6.13"

