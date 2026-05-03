package actividadEjercicio4;

import actividad01.ExceptionIsEmpty;

public class TestPriorityQueueHybrid {
    public static void main(String[] args) throws ExceptionIsEmpty {

        PriorityQueueHybrid<String, Integer> pq =
                new PriorityQueueHybrid<>(3);

        System.out.println("=== Insertando elementos ===");
        pq.enqueue("A", 2, 5);
        pq.enqueue("B", 2, 1);
        pq.enqueue("C", 1, 3);
        pq.enqueue("D", 2, 3);

        System.out.println("=== Estado interno ===");
        System.out.println(pq);
 
        System.out.println("Siguiente a atender: " + pq.front()); // B

        System.out.println("=== Procesando con dequeue ===");
        while (!pq.isEmpty()) {
            System.out.println("Procesando: " + pq.dequeue());
        }

        System.out.println("\n=== Excepción en cola vacía ===");
        try {
            pq.dequeue();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }

        System.out.println("\n=== Prueba extra con Double como value ===");
        PriorityQueueHybrid<String, Double> pq2 =
                new PriorityQueueHybrid<>(3);
        pq2.enqueue("X", 1, 2.5);
        pq2.enqueue("Y", 1, 0.8);
        pq2.enqueue("Z", 2, 1.2);
        System.out.println(pq2);

        while (!pq2.isEmpty()) {
            System.out.println("Procesando: " + pq2.dequeue());
        }
    }
}