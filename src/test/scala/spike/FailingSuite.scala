package spike

class FailingSuite extends munit.FunSuite {
  test("deliberately red") {
    assertEquals(Greeting.goodbye("world"), "Farewell, world!")
  }
}
