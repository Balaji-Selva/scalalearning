package playground.basics

object Functions extends App{

  //function declaration, parameters, return type and single expression and blocks
  // return type auto figured out based on the last return expression
  def aFunction(a: Int, b: Int): Int = a+b // {}
  println(aFunction(2,3))

  //parameter less function call with empty params
  def bFunction(): String = "hello"
  println(bFunction())

  //recursive function
  //for recursive function return type is must else it will throw error
  def repeatedFunction(aString: String, n: Int): String = {
    if(n ==1) aString
    else aString + repeatedFunction(aString, n-1)
  }

  println(repeatedFunction("hello", 3))

  // when you need loops, use recursion
  // unit equals to void
  def aFunctioinWithSideEffects(aString: String): Unit = println(aString)
  println(aFunctioinWithSideEffects("test"))

  def aBigFunction(n: Int): Int = {
    def aSmallFunction(a:Int, b: Int): Int = a + b
    aSmallFunction(n,n-1)
  }

  //return type of the auxiliary function will be the last expression return value
  // we can call any number of inside function and create an expression and returns the value
  println(aBigFunction(10))


  //Exercises
  def greatingsFunction(name: String, age: Int): String = s"Hi, my name is $name and I am $age years old"

  println(greatingsFunction("balaji", 35))

  //s Variable substitution
  //s"Hello $name"
  //f Formatted strings
  //f"Age: $age%02d"
  //raw Doesn 't process escape sequences raw"Hello\nWorld"

  val name = "Balaji"
  val age = 35
  val salary = 32500.50

  println(f"My name is $name%s")
  println(f"My age is $age%d")
  println(f"My salary is $salary%.2f")

  def factorialFunction(n: Int): Int = {
    if(n <= 1) 1
    else n * factorialFunction(n-1)
  }
  println(factorialFunction(5))

  def fibonaci(n: Int): Int = {
    if(n<=1) n
    else
      fibonaci(n-1) + fibonaci(n-2)
  }

  println(fibonaci(8))

  def isPrime(n: Int): Boolean = {
    def isPrimeUntil(t: Int): Boolean =
      if (t <= 1) true
      else n % t != 0 && isPrimeUntil(t-1)
    isPrimeUntil(n /2 )  
  }

  println(isPrime(5))
  println(isPrime(4))
}
