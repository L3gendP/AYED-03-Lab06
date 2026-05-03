package actividadPrioridadColas;

import actividad01.ExceptionIsEmpty;

public class TestMultiPriorityQueue {
    public static void main(String[] args) throws ExceptionIsEmpty {

        MultiPriorityQueue<String> mpq = new MultiPriorityQueue<>(3);

        System.out.println("=== Insertando elementos ===");
        mpq.enqueue("A", 0);
        mpq.enqueue("B", 2);
        mpq.enqueue("C", 1);
        mpq.enqueue("D", 2);

        System.out.println(mpq);

        System.out.println("Siguiente a atender: " + mpq.front()); // B

        System.out.println("=== Procesando con dequeue ===");
        while (!mpq.isEmpty()) {
            System.out.println("Procesando: " + mpq.dequeue());
        }

        System.out.println("\n=== Excepción en cola vacía ===");
        try {
            mpq.dequeue();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }

        System.out.println("\n=== Prueba con prioridad fuera de rango ===");
        mpq.enqueue("Z", 5);
    }
}