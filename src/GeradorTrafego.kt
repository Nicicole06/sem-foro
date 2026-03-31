import kotlin.concurrent.thread
import kotlin.random.Random

class GeradorTrafego {

    fun iniciar() {

        thread {

            var contador = 1

            while (true) {

                val carro = Carro(contador++)

                println("🚗 [CHEGADA] Carro #${carro.id} chegou à fila")

                Configuracao.filaDoSemaforo.add(carro)

                // chegada aleatória entre 1 e 3 segundos
                Thread.sleep(Random.nextLong(1000, 3000))
            }
        }
    }
}