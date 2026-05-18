fun main() {
    val data = listOf<String?>(
        "Kotlin", "Java", null, "kotlin", "python",
        "JAVA", "123", "Kotlin!", "  ", "Java?", "KOTLIN", "  "
    )

    val result = data
        .filterNotNull()
        .filter { it.isNotBlank() }
        .filter { it.all { char -> char.isLetter() } }
        .groupingBy { it.lowercase() }
        .eachCount()
        .filter { it.value > 1 }

    result.forEach { (word, count) ->
        println("$word: $count")
    }
}