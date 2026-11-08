fun main() {
    print("Enter a lowercase letter: ")
    val ch = readln()[0]

    if (ch in 'a'..'z') {
        val shifted = 'a' + (ch - 'a' + 1) % 26
        println(shifted)
    } else {
        println(ch)
    }
}