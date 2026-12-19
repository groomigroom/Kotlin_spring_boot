/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
fun main() {
	groomi@for (i in 1..10) {
        for (j in 1..10) {
            if (i == 1 && j == 2) break@groomi
            println(i + j)
        }
    }
}
/*
2
*/
