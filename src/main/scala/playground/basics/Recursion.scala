package playground.basics

import scala.annotation.tailrec

object Recursion extends App {
  def factorail(n: Int) : Int = {
    if(n <=1 ) 1
    else {
      println("computing factorial of : " + n + " I first need factorial of " + (n-1))
      var result = n * factorail(n-1)
      println("Computed factorial of : " + n)
      result
    }
  }
  println(factorail(10))
  // println(factorail(50000)) stack overflow error use loops
  //use tail recursion for optimization and avoid stack overflow error

  def anotherFactorial(n: Int) : BigInt = {
    @tailrec
    def factHelper(x: Int, accumulator: BigInt) : BigInt = {
      if (x <= 1) accumulator
      else factHelper(x-1, x * accumulator)
    }
    factHelper(n,1)
  }
  println(anotherFactorial(10))

  //concatenate string n times
  def repeatString(str: String, n: Int): String = {
    @tailrec
    def helper(count: Int, result: String) : String = {
      if(count == 1) {
        result
      }
      else {
        helper(count-1, result + "" + str)
      }
    }
    helper(n,str)
  }
  println(repeatString("balaji", 3))

  //Fibonacci using tail recursive
  def fibonacci(n: Int): BigInt = {
    if (n < 0) {
      println("Negative numbers are not allowed")
      BigInt(0)
    }
    else {
      @tailrec
      def helper(
                  count: Int,
                  a: BigInt,
                  b: BigInt
                ): BigInt = {
        if (count == 0)
          a
        else {
          println(a)
          helper(count - 1, b, a + b)
        }
      }
      helper(n, 0, 1)
    }
  }
  fibonacci(-1)
  println(fibonacci(5))

  //tail recursive for prime
  def isPrime(n: Int): Boolean = {
    if (n <= 1)
      false
    else {
      @tailrec
      def check(divisor: Int): Boolean = {
        if (divisor * divisor > n)
          true
        else if (n % divisor == 0)
          false
        else
          check(divisor + 1)
      }
      check(2)
    }
  }
  println(isPrime(7))
}
