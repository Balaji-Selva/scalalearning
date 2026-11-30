package playground.basics

object TypeReferences extends App{
  //compiler will determine the type from the right side

  val x = 22 + 22 // identified using right hand side
  val y: Int = 33 //if define explicit then use that type
  def function(a: Int, b: Int) = a+b// the same way by default it will identify the return type as its own
  // but for recursive we need to define the return type based on the multiple recursive called
  def recursiveFunction(a: Int): Int= {
    if(a == 1) 1
    recursiveFunction(a-1)
  }
  println(recursiveFunction(10))
}
