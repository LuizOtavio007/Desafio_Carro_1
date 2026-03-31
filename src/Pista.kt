class Pista(
    private val carros: List<Carro>,
    private val voltas: Int,
    private val clima: String
) {

    fun iniciarCorrida() {
        val resultados = mutableMapOf<Carro, Double>()

        for (carro in carros) {
            val desempenho = carro.calcularDesempenho(
                clima,
                carro.piloto.habilidade
            )
            resultados[carro] = desempenho
        }

        val ranking = resultados.toList()
            .sortedByDescending { (_, valor) -> valor }

        println(" RESULTADO DA CORRIDA ($clima - $voltas voltas)\n")

        ranking.forEachIndexed { index, (carro, _) ->
            println("${index + 1}º - ${carro.nome} | Piloto: ${carro.piloto.nome}")
        }
    }
}