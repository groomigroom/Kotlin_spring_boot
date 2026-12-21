
fun main() {
    var a = Person("김구름", 2017)
    var b = Person("김구름2", 2018)
    var c = Person("김구름3", 2019)
    println("안녕. ${a.birthYear}년생 ${a.name}이다.")
    b.introduce()
    c.introduce()
}

class Person (var name:String, val birthYear:Int) {
	init{
        println("${this.birthYear}년생, ${this.name}입니다.")
    }
    
    constructor(name:String) : this(name, 1997) {
        println("보조 생성자 사용됨")
    }
}
