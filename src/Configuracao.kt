import java.util.LinkedList
import java.util.Queue

object Configuracao {

    // fila de carros esperando o semáforo
    val filaDoSemaforo: Queue<Carro> = LinkedList()

    // tempos em milissegundos
    const val TEMPO_VERMELHO = 10000L
    const val TEMPO_VERDE = 5000L
}

data class Carro(val id: Int)