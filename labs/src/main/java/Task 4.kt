fun main() {
    print("Enter digit: ")
    val line = readln()
    val ch = line[0]

    val value = ch - '0' // Char - Char = Int
    println("value = $value")
    println(value * 2)
}