fun main() {
    print("Enter text: ")
    val line = readln()
    val ch = line[0]

    println(ch.isDigit())
    println(ch.isLetter())
    println(ch.isWhitespace())
    println(ch.lowercaseChar())
    println(ch.uppercaseChar())
}