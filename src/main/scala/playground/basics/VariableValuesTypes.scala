package playground.basics

object VariableValuesTypes extends App {
  //val are immutable
  val x: Int = 10
  println(x)

  //val - compiler auto assigns the type of the val, and when reassign with different type val throws an exception

  val y = 10
  println(y)
  //y="str"

  val aString: String = "hello"
  val aBoolean: Boolean = false
  val aChar: Char = 'a'
  val anInt: Int = 10 // 4 bytes
  val aShort: Short = 1002 // 2 bytes
  val aLong: Long = 12l // 8 bytes
  val aFloat: Float = 10.20
  val aDouble: Double = 10.30
  

  //var allows to change the values, it muttable
  var aVar = 30
  println(aVar)
  aVar = 40
  println(aVar)
}