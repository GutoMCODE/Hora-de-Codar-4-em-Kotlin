fun main() {
    val frutas = mutableListOf("Maça", "Banana", "Laranja", "Uva", "Manga")

    println("Lista de frutas disponíveis: $frutas")

    while (frutas.isNotEmpty()) {
        print("\nDigite o nome de uma fruta: ")
        val frutaDigitada = readln()?.trim()?.capitalize()

        val frutasDigitada = ""
        if (frutaDigitada != null && frutas.contains(frutasDigitada)) {
            frutas.remove(frutaDigitada)
            println("Fruta foi retirada da lista.")
        } else {
            println("Fruta indisponivel no nosso mercado.")
        }

        if (frutas.isNotEmpty()) {
            println("Fruta restantes: $frutas")
        }
    }
    println("Lista de compra finalizada.")
}