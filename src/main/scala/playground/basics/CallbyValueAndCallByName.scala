package playground.basics

object CallbyValueAndCallByName extends App {
  def callByValue(x: Long) : Unit = {
    println(x) // each time prints the same value because value getting passed here
    println(x) //each time prints the same value because value getting passed here
  }

  def callByName(x: => Long) : Unit = {
    println(x) // each time different value gets printed because each time whatever passing the same getting coppied here
    println(x)

    //call by name will get evaluated at the time of usage, recursive function is used in call by name means then will get stack over flow error
  }

  callByName(System.nanoTime())
  callByValue(System.nanoTime())
}
