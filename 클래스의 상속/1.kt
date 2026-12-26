fun main() {
    var a = Animal("groomi", 9, "puppy")
    var b = Dog("groomi", 9)

    a.introduce()
    b.introduce()
    b.bark()

    var c = GroomiGroom("groomigroom", 2)
    c.introduce()
    c.meow()
}

//클래스가 상속할 수 있도록 open 사용함
open class Animal (var name: String, var age:Int, var type:String) {
    fun introduce() {
        println("저는 ${type} ${name}이고, ${age}살 입니다.")
    }
}

class Dog (name: String, age: Int) : Animal(name, age, "멍멍이") {
    fun bark() {
        println("groomi is cute")
    }
}

class GroomiGroom (name: String, age:Int) : Animal(name, age, "catty") {
    fun meow() {
        println("yaooooong")
    }
}

/*
저는 puppy groomi이고, 9살 입니다.
저는 멍멍이 groomi이고, 9살 입니다.
groomi is cute
저는 catty groomigroom이고, 2살 입니다.
yaooooong
*/
