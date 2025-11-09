fun main() {
    val estudantes = mutableListOf<String>() // lisa para armazenar os nomes dos estudantes

    println("CADASTRO DE ESTUDANTES")
    println("Digite o nome do estudante ou 'PARE' para encerrar.")

    while (true) {
        print("Nome: ")
        val entrada = readln()?.trim() ?: ""

        if (entrada.equals("PARE", ignoreCase = true)) {
            break
        }

        if (entrada.isNotEmpty()) {
            estudantes.add(entrada)
        } else {
            println("Nome inválido, tente novamente.")
        }
    }

    println("Total de estudantes cadastrados: ${estudantes.size}")

    if (estudantes.isNotEmpty()) {
        println("Lista de estudantes: ")
        for ((indice, nome) in estudantes.withIndex()) {
            println("${indice + 1}. $nome")
        }
    } else {
        println("Nnehum estudante foi cadastrado.")
    }

}