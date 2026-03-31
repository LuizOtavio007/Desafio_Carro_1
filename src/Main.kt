fun main() {

    val p1 = Piloto("Lewis", 35, 0.95)
    val p2 = Piloto("Max", 27, 0.92)
    val p3 = Piloto("Charles", 26, 0.90)

    val c1 = Carro(
        "Mercedes",
        90.0, 85.0, 80.0,
        100.0, 10.0,
        88.0,
        p1
    )

    val c2 = Carro(
        "RedBull",
        92.0, 88.0, 78.0,
        100.0, 11.0,
        85.0,
        p2
    )

    val c3 = Carro(
        "Ferrari",
        89.0, 87.0, 82.0,
        100.0, 12.0,
        86.0,
        p3
    )

    val carros = listOf(c1, c2, c3)

    val pista = Pista(carros, 10, "Sol")

    pista.iniciarCorrida()
}