fun main() {
  var a = 1234
  var b = 1234L

  var c = 12.45 //Double 형
  var g = true
  var h = 'c'
    
  println(add(5, 6, 7)) //18
  println(add2(5, 6, 7)) //18
}
fun add (a: Int, b: Int, c: Int): Int {
  return a + b + c
}
fun add2(a: Int, b: Int, c: Int) = a + b + c
