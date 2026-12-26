fun main() {

    var t = Tiger()
    t.eat()

    var r = Rabbit()
    r.eat()
    r.sniff()

    var d = Dog()
    d.run()
    d.eat()
}

open class Animal {
    open fun eat() {
        println("먹어요")
    }
}

class Tiger : Animal() {
    override fun eat() {
        println("신나게 먹어요")
    }
}

abstract class Animal2 {
    abstract fun eat()
    fun sniff() {
        println("킁킁")
    }
}

class Rabbit : Animal2() {
    override fun eat() {
        println("당근 먹기 싫어요")
    }
}

interface Runner {
    fun run()
}

interface Eater {
    fun eat() {
        println("음식 먹기")
    }
}

class Dog : Runner, Eater {
    override fun run() {
        println("열심히 날라다녀오")
    }
    override fun eat() {
        println("사료 먹어요")
    }
}
