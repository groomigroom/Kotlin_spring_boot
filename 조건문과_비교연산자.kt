fun main() {
    var a = 7
    
    if (a > 10) {
        println("a는 10보다 크다")
    } else {
        println("안 크다")
    }
    
    doWhen(1)
    doWhen("groomi")
    doWhen(12L)
    doWhen(3.141459)
    doWhen("kotlin")
    
    doWhen2(1)
    doWhen2("groomi")
    doWhen2(12L)
    doWhen2(3.141459)
    doWhen2("kotlin")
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

fun doWhen2(a : Any) {
    var result = when(a) {
        1 -> "int 1"
        "groomi" -> "groomi is"
        is Long -> "Long type"
        !is String -> "not String"
        else -> "no no"
    }
    
    println(result)
}
