// Latihan 1 — Kalkulator Operasi (Higher-Order Function)

data class Contoh(val a: Int, val b: Int, val op: (Int, Int) -> Int)

fun fungsiKalkulator(a: Int, b: Int, fungsi: (Int, Int) -> Int): Int {
    return fungsi(a, b)
}

fun main() {
    val add: (Int, Int) -> Int = { x, y -> x + y }
    val sub: (Int, Int) -> Int = { x, y -> x - y }
    val mul: (Int, Int) -> Int = { x, y -> x * y }

    // TODO: Buat aman untuk y == 0 (pilih strategi kelompok)
    val div: (Int, Int) -> Int = { x, y ->
        if (y == 0) throw IllegalArgumentException("div zero")
        x / y
    }

    val tests = listOf(
        Contoh(10, 5, add),
        Contoh(10, 5, sub),
        Contoh(10, 5, mul),
        Contoh(10, 5, div),
        Contoh(10, 0, div),
        Contoh(-8, 2, div)
    )

    for ((a, b, op) in tests) {
        // TODO: Tampilkan output yang rapi
        try {
            val result = fungsiKalkulator(a, b, op)
            val symbol = when (op) {
                add -> "+"
                sub -> "-"
                mul -> "*"
                div -> "/"
                else -> "?"
            }
            println("$a $symbol $b = $result")
        } catch (e: IllegalArgumentException) {
            println("$a / $b = ERROR (${e.message})")
        }
    }
}