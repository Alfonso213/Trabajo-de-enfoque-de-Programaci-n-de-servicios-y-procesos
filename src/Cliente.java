import java.util.concurrent.Semaphore;

// Clase Cliente, extiende Thread representando cada cliente
public class Cliente extends Thread {
    private Semaphore semaforo;   // Semáforo para vehículos
    private String nombre;
    private int idVehiculo;   // id vehículo
    
    // Constructor clase Cliente
    public Cliente(Semaphore semaforo, String nombre, int numeroVehiculo) {
        this.semaforo = semaforo;
        this.nombre = nombre;
        this.idVehiculo = numeroVehiculo;
    }
    
    // Método que se ejecuta cuando el hilo comienza a trabajar
    public void run() {
        try {
            // Intentar adquirir el semáforo
            semaforo.acquire();   
            
            System.out.println(nombre + " probando vehículo " + idVehiculo);
            
            // Tiempo que tarda el cliente en probar el vehículo
            Thread.sleep((long)(Math.random() * 5000));  // Espera aleatoria entre 0 y 5000 ms
            
            // Cliente termina de probar el vehículo
            System.out.println(nombre + " terminó de probar el vehículo " + idVehiculo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Liberar el semáforo 
            semaforo.release(); 
        }
    }
}
