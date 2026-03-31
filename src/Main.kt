fun main() {

    println("=== INICIANDO SIMULADOR DE SEMÁFORO ===\n")

    val gerador = GeradorTrafego()
    val semaforo = ControladorSemaforo ()


    val threadTrafego = Thread {
        gerador.iniciar()
    }

    val threadSemaforo = Thread {
        semaforo.iniciar()
    }

    threadTrafego.start()
    threadSemaforo.start()

    // simulação por 1 minuto
    Thread.sleep(60000)

    println("\n=== ENCERRANDO SIMULAÇÃO ===")

    threadTrafego.interrupt()
    threadSemaforo.interrupt()

    println("=== FIM DA SIMULAÇÃO ===")
}