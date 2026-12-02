package playground.basics

object OperationsInString extends App {
  val str: String = "Hello Welcome To Scala Programming Language"
  println(str.charAt(0))
  println(str.substring(11, 18))
  println(str.length)
  println(str.split(" ").toList)
  println(str.toLowerCase)
  //we have multiple other string functions, it's running on top of jvm, whichever string operations we have in java the same we have
  //other than that in scala we have some string utilities

  val numberString: String = "45"
  val numberStringToInt: Int = numberString.toInt
  println('a' +: numberString :+ 'b') // prepending and appending is scala specific
  println(str.take(2))

  //s Interpolator
  // using s Interpolator we can add and execute expression over the string
  val name = "Balaji"
  val age = 12
  val greetings = s"Hello my name is $name and age is $age"
  val anotherString = s"Hello my name is $name and age is ${age+1}"
  println(greetings)
  println(anotherString)
