package playground.basics

object Expression extends App{
  val x = 1+2 // Expression, compillor auto identify the type
  println(x)
  println(2+3*4)
  //mathematical expression
  // + - * / & ! ^ << >> <<< (right shift with zero extension)

  println(1 == x)

  //relational operators == != >= <=
  //boolean expression for logical operators ! && ||
  println(!(1==x))
  //assigning values using opperators
  var aVariable = 2
  aVariable += 3
  println(aVariable)

  //instruction vs expression
  // if expression
  val aCondition = true
  val aContionedValue = if(aCondition) 5 else 3 // if expression not instruction
  println(aContionedValue) //instruction

  var i = 0;
  while (i < 10) {
    println(i);
    i +=1;
  }

  //Everything in scala is an expression

  val aAssignedValue = (aVariable = 4) //reutrns unit equals to void
  println(aAssignedValue)


  //side effects: println(), while, reassigning returns unit
  // code blocks

  val aCodeBlock = {
    val y =2;
    println(y)
    if (y == 2) 2 else 4 // last return value is assigned to val or var
  }
  println(aCodeBlock)

  // difference between "hello world" vs println("hello world") string and unit
  val someValue = {
    2 < 3
  }
  println(someValue)
  val someOtherValue = {
    if(someValue) 239 else 906
    42
  }
  println(someOtherValue)
}
