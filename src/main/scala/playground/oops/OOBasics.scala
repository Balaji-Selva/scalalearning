package playground.oops

object OOBasics extends App{
  var person = new Person // instantiation means actual memory
  println(person)

  var employee = new Employee(10, "balaji")
  //println(employee.name) name is class data member directly its is not accessible from outside Employee class its private
  // if we want to access the name parameter in outside make its val and it as a field
  // but no need to make it all as fields, make it only whichever needs to be accessed outside

  var employeen = new EmployeeN(10, "balaji")
  println(employeen.name)
}
class Person // class maintains the dat and behavior of the code

class Employee(empId : Int, name: String)

class EmployeeN(empId : Int, val name: String)
