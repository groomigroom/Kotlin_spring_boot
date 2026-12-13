fun main() {
    var a = 7
    
    if (a > 10) {
        println("a는 10보다 크다")
    } else {
        println("안 크다")
    }
}

fun doWhen(a : Any) {
    when(a) {
        1 -> println("int 1")
        "groomi" -> println("groomi is")
        is Long -> println("Long type")
        !is String -> println("not String")
        else -> println("no no")
    }
}
