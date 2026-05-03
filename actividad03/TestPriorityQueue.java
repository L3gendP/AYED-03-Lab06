package actividad03;

import actividad01.ExceptionIsEmpty;

public class TestPriorityQueue {
    public static void main(String[] args) throws ExceptionIsEmpty {

        PriorityQueue<String, Integer> pq = new PriorityQueueLinkSort<>();

        System.out.println("=== Insertando elementos ===");
        pq.enqueue("Tarea C",  1);
        pq.enqueue("Tarea A",  5);
        pq.enqueue("Tarea D",  1);
        pq.enqueue("Tarea B",  3);
        pq.enqueue("Tarea E", 10);
        pq.enqueue("Tarea F",  3);

        System.out.println("Cola : " + pq);

        System.out.println("\n=== Consultas ===");
        System.out.println("front() → mayor prioridad : " + pq.front()); // Tarea E
        System.out.println("back()  → menor prioridad : " + pq.back());  // Tarea D

        System.out.println("\n=== Procesando con dequeue ===");
        while (!pq.isEmpty()) {
            System.out.println("Procesando: " + pq.dequeue());
        }

        System.out.println("\n=== Excepción en cola vacía ===");
        try {
            pq.dequeue();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }

        System.out.println("\n=== Prueba con Double como prioridad ===");
        PriorityQueue<String, Double> pq2 = new PriorityQueueLinkSort<>();
        pq2.enqueue("Proceso X", 0.9);
        pq2.enqueue("Proceso Y", 0.3);
        pq2.enqueue("Proceso Z", 0.6);
        System.out.println("Cola: " + pq2);
        System.out.println("front() : " + pq2.front()); // Proceso X
        System.out.println("back()  : " + pq2.back());  // Proceso Y
    }
}