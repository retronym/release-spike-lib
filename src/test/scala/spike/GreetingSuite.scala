package spike

class GreetingSuite extends munit.FunSuite {
  test("hello") {
    assertEquals(Greeting.hello("world"), "Hello, world!")
  }
}
