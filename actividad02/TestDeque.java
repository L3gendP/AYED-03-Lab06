package actividad02;

import actividad01.ExceptionIsEmpty;

public class TestDeque {
    public static void main(String[] args) throws ExceptionIsEmpty {

        DequeLink<Integer> deque = new DequeLink<>();

        System.out.println("=== addLast (como cola normal) ===");
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        System.out.println(deque);         

        System.out.println("=== addFirst (como pila) ===");
        deque.addFirst(5);
        deque.addFirst(1);
        System.out.println(deque);          

        System.out.println("Primero : " + deque.getFirst()); // 1
        System.out.println("Último  : " + deque.getLast());  // 30

        System.out.println("=== removeFirst ===");
        System.out.println("Eliminado: " + deque.removeFirst()); // 1
        System.out.println(deque);          

        System.out.println("=== removeLast ===");
        System.out.println("Eliminado: " + deque.removeLast());  // 30
        System.out.println(deque);          

        System.out.println("=== Prueba con String ===");
        DequeLink<String> dequeStr = new DequeLink<>();
        dequeStr.addLast("Ana");
        dequeStr.addLast("Luis");
        dequeStr.addFirst("Zoe");
        System.out.println(dequeStr);       // [Zoe <-> Ana <-> Luis]
        dequeStr.removeLast();
        System.out.println(dequeStr);       // [Zoe <-> Ana]

        System.out.println("=== Excepción en deque vacío ===");
        DequeLink<Integer> vacio = new DequeLink<>();
        try {
            vacio.removeFirst();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }
    }
}