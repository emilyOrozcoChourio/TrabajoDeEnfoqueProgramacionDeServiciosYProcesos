import java.util.concurrent.Semaphore;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Concesionario {
    public static void main(String[] args) {
        // Solo 4 vehículos disponibles
        Semaphore semaforo = new Semaphore(4);

        // Cola con los vehículos (1 a 4)
        BlockingQueue<Integer> vehiculos = new ArrayBlockingQueue<>(4);
        for (int i = 1; i <= 4; i++) {
            vehiculos.add(i);
        }

        // Creamos 9 clientes
        for (int i = 1; i <= 9; i++) {
            Cliente cliente = new Cliente("Cliente_" + i, i, semaforo, vehiculos);
            cliente.start();
        }
    }
}
