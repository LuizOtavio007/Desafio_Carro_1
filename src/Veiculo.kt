open class Veiculo(
    protected val velocidade: Double,
    protected val aceleracao: Double,
    protected val freio: Double,
    protected val resistencia: Double
) {
    open fun calcularDesempenho(clima: String, habilidade: Double): Double {
        var fatorClima = 1.0

        when (clima) {
            "Chuva" -> fatorClima = 0.8
            "Sol" -> fatorClima = 1.1
        }

        return (velocidade * 0.4 +
                aceleracao * 0.3 +
                freio * 0.1 +
                resistencia * 0.2) * habilidade * fatorClima
    }
}