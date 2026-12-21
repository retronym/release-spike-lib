ThisBuild / organization := "io.github.retronym.releasespike"
ThisBuild / scalaVersion := "2.13.18"
ThisBuild / crossScalaVersions := Seq("2.13.18", "3.3.9")
ThisBuild / version := "0.0.0-SNAPSHOT"
ThisBuild / versionScheme := Some("early-semver")
ThisBuild / homepage := Some(url("https://github.com/retronym/release-spike-lib"))
ThisBuild / licenses := List("Apache-2.0" -> url("https://www.apache.org/licenses/LICENSE-2.0"))
ThisBuild / scmInfo := Some(ScmInfo(url("https://github.com/retronym/release-spike-lib"), "scm:git:https://github.com/retronym/release-spike-lib.git"))
ThisBuild / developers := List(Developer("retronym", "Jason Zaugg", "noreply@example.com", url("https://github.com/retronym")))

lazy val root = project
  .in(file("."))
  .settings(
    name := "release-spike-lib",
    libraryDependencies += "org.scalameta" %% "munit" % "1.3.7" % Test
  )
