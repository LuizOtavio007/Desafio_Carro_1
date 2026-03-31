class Carro(
    val nome: String,
    velocidade: Double,
    aceleracao: Double,
    freio: Double,
    val tanque: Double,
    val consumo: Double,
    resistencia: Double,
    val piloto: Piloto
) : Veiculo(velocidade, aceleracao, freio, resistencia) {

    override fun calcularDesempenho(clima: String, habilidade: Double): Double {
        val base = super.calcularDesempenho(clima, habilidade)
        val eficiencia = tanque / consumo
        return base * (eficiencia / 10)
    }
}