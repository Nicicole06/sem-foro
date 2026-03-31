import kotlin.concurrent.thread

class ControladorSemaforo {

    fun iniciar() {

        thread {

            while (true) {

                // 🔴 VERMELHO
                println("\n🔴 [SEMÁFORO] VERMELHO - aguardando ${Configuracao.TEMPO_VERMELHO / 1000}s")
                Thread.sleep(Configuracao.TEMPO_VERMELHO)

                // 🟢 VERDE
                println("\n🟢 [SEMÁFORO] VERDE - liberado por ${Configuracao.TEMPO_VERDE / 1000}s")

                val inicioVerde = System.currentTimeMillis()

                while (
                    System.currentTimeMillis() - inicioVerde < Configuracao.TEMPO_VERDE
                ) {

                    val carro = Configuracao.filaDoSemaforo.poll()

                    if (carro != null) {

                        println("💨 [FLUXO] Carro #${carro.id} passou pelo semáforo")

                        // tempo para atravessar
                        Thread.sleep(800)

                    } else {

                        // fila vazia
                        Thread.sleep(100)

                    }
                }
            }
        }
    }
}