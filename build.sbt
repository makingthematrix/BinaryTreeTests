ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "3.8.3"

lazy val scalatest_tests = (project in file("scalatest_tests"))
  .settings(
    name := "BinaryTreeTests-ScalaTest",
    libraryDependencies ++= Seq(
      "org.scalatest" %% "scalatest" % "3.2.20" % Test
    )
  )

lazy val munit_tests = (project in file("munit_tests"))
  .settings(
    name := "BinaryTreeTests-mUnit",
    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.3.0" % Test
    )
  )

lazy val specs2_tests = (project in file("specs2_tests"))
  .settings(
    name := "BinaryTreeTests-Specs2",
    libraryDependencies ++= Seq(
      "org.specs2" %% "specs2-core" % "5.9.0" % Test
    )
  )

lazy val junit_tests = (project in file("junit_tests"))
  .settings(
    name := "BinaryTreeTests-JUnit5",
    libraryDependencies ++= Seq(
      "org.junit.jupiter" % "junit-jupiter-api" % "6.0.3" % Test,
      "org.junit.jupiter" % "junit-jupiter-engine" % "6.0.3" % Test
    ),
    Test / testFrameworks := List(new TestFramework("JUnit5"))
  )

lazy val utest_tests = (project in file("utest_tests"))
  .settings(
    name := "BinaryTreeTests-uTest",
    libraryDependencies ++= Seq(
      "com.lihaoyi" %% "utest" % "0.9.5" % Test
    ),
    testFrameworks += new TestFramework("utest.runner.Framework")
  )

lazy val root = (project in file("."))
  .aggregate(scalatest_tests, munit_tests, specs2_tests, junit_tests, utest_tests)
