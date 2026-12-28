val a = "패키지 스코프"

class B {
    val a = "클래스 스코프"
    fun print() {
        println(a)
    }
}

fun main() {
    val a = "함수 스코프"
    println(a)
    B().print()
}

/*
함수 스코프
클래스 스코프
 */

/*
패키지 스코프에서는
public 기본값
internal 같은 모듈 내애서만
private 같은 파일 내에서만

클래스 스코프에서는
protected
 */
