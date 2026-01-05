import java.util.concurrent.Semaphore;
import java.util.concurrent.BlockingQueue;

public class Cliente extends Thread {
    private String nombre;
    private int idCliente;
    private Semaphore semaforo;
    private BlockingQueue<Integer> vehiculos;

    public Cliente(String nombre, int idCliente, Semaphore semaforo, BlockingQueue<Integer> vehiculos) {
        this.nombre = nombre;
        this.idCliente = idCliente;
        this.semaforo = semaforo;
        this.vehiculos = vehiculos;
    }

    @Override
    public void run() {
        try {
            // Esperar turno
            semaforo.acquire();

            // Tomar un vehículo disponible
            int vehiculo = vehiculos.take();

            System.out.println(nombre + " ... probando vehículo ... " + vehiculo);
            Thread.sleep((long) (Math.random() * 3000 + 1000));
            System.out.println(nombre + " ... terminó de probar el vehículo ... " + vehiculo);

            // Devolver vehículo a la cola
            vehiculos.put(vehiculo);

            // Liberar turno
            semaforo.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
