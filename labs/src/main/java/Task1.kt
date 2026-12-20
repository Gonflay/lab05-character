fun main() {
    // Char — это один символ в одинарных кавычках ('K'),
    // а String — это строка (последовательность символов) в двойных кавычках ("K"),
    // поэтому 'K' и "K" имеют разные типы, хотя выглядят одинаково.
    val letter: Char = 'K'
    val word: String = "K"

    println(letter)
    println(word)

    // word[0] достаёт первый символ строки — это уже Char
    println(word[0])
    println(word[0] == letter)
}