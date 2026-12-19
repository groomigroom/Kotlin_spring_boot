/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
fun main() {
    var a = 0
    while (a < 5) {
        println(a++)
    }
    println()
    for (i in 0..9) {
        println(i)
    }
    println()
    for (i in 0..9 step 3) {
        println(i)
    }
    println()
    for (i in 9 downTo 0) {
        println(i)
    }
    println()
    for (i in 'a'..'e') {
        println(i)
    }
        
}

/*
0
1
2
3
4

0
1
2
3
4
5
6
7
8
9

0
3
6
9

9
8
7
6
5
4
3
2
1
0

a
b
c
d
e
*/
