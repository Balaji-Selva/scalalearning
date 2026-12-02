package playground.basics

object DefaultAndNamedArgs extends App {

  //default argument is getting passed for accumulator
  def factorial(n: Int, acc: Int = 1): Int = {
    if (n <= 1) acc
    else factorial(n - 1, acc * n)
  }
  //with default arguments
  println(factorial(10))
  //without default arguments
  println(factorial(10,1))

  def savePicture(format:String = "jpg", width: Int, height: Int) = println("picture saved")

  // will throw an compiler error with argument mismatch, when we have first default value
  //savePicture(100,100);
  //pass with every leading arguments
  //passing with named arguments will resolve the error
  savePicture(width = 100, height = 20)
}
