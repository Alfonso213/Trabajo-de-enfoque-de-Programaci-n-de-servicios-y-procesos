import java.util.concurrent.Semaphore;

// Clase principal que simula el concesionario
public class Concesionario {
    public static void main(String[] args) {
        // Número de vehículos disponibles limita el semaforo
        Semaphore semaforo = new Semaphore(4); 
        
        // Crear y lanzar 9 clientes
        for (int i = 1; i <= 9; i++) {
            // Cada cliente se asigna a un vehículo de forma cíclica
            new Cliente(semaforo, "Cliente " + i, (i % 4) + 1).start();  
        }
    }
}
