package actividad01;

public class TestQueue {
    public static void main(String[] args) throws ExceptionIsEmpty {

        System.out.println("=== Prueba con Integer ===");
        QueueArray<Integer> colaInt = new QueueArray<>(5);

        colaInt.enqueue(10);
        colaInt.enqueue(20);
        colaInt.enqueue(30);
        System.out.println("Cola: " + colaInt);           // [10, 20, 30]
        System.out.println("Front: " + colaInt.front());  // 10

        colaInt.dequeue();
        System.out.println("Tras dequeue: " + colaInt);   // [20, 30]

        colaInt.enqueue(40);
        colaInt.enqueue(50);
        colaInt.enqueue(60);
        colaInt.enqueue(70);  // llena
        colaInt.enqueue(80);  // "Cola llena"
        System.out.println("Cola: " + colaInt);

        System.out.println("\n=== Prueba con String ===");
        QueueArray<String> colaStr = new QueueArray<>(3);

        colaStr.enqueue("Ana");
        colaStr.enqueue("Luis");
        colaStr.enqueue("María");
        System.out.println("Cola: " + colaStr);
        System.out.println("Front: " + colaStr.front());

        System.out.println("Atendiendo: " + colaStr.dequeue());
        System.out.println("Atendiendo: " + colaStr.dequeue());
        System.out.println("Atendiendo: " + colaStr.dequeue());

        // Desencolar cuando está vacía -> lanza excepción
        try {
            colaStr.dequeue();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Excepción: " + e.getMessage());
        }
    }
}