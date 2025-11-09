fun main() {
    val planetas = arrayOf("Terra", "Marte", "Plutão", "Vênus", "Júpiter", "Saturno")

    print("Digite o nome de um planeta: ")

    val entrada = readln()?.trim() ?: ""

    // verifica se o planeta está na lista

    val planetaEncontrado = planetas.any { it.equals(entrada, ignoreCase = true) }

    if (planetaEncontrado) {
        println("O planeta \"$entrada\" está na lista!")
    } else {
        println("O planeta \"$entrada\" não está na lista.")
    }
}