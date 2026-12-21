
fun main() {
    var a = Person("김구름", 2017)
    var b = Person("김구름2", 2018)
    var c = Person("김구름3", 2019)
    println("안녕. ${a.birthYear}년생 ${a.name}이다.")
    b.introduce()
    c.introduce()
}

class Person (var name:String, val birthYear:Int) {
    fun introduce() {
        println("안녕. ${birthYear}년생 ${name}이다.")
    }
}

/*
안녕. 2017년생 김구름이다.
안녕. 2018년생 김구름2이다.
안녕. 2019년생 김구름3이다.
*/
