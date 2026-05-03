package actividadPilaLista;

import actividad01.ExceptionIsEmpty;

public class TestStack {
    public static void main(String[] args) throws ExceptionIsEmpty {

        System.out.println("=== Prueba con Integer ===");
        StackLink<Integer> pilaInt = new StackLink<>();

        pilaInt.push(10);
        pilaInt.push(20);
        pilaInt.push(30);
        System.out.println(pilaInt);
        System.out.println("top() : " + pilaInt.top());

        System.out.println("pop() : " + pilaInt.pop());
        System.out.println("pop() : " + pilaInt.pop());
        System.out.println(pilaInt);

        pilaInt.push(99);
        System.out.println(pilaInt);

        System.out.println("\n=== Prueba con String ===");
        StackLink<String> pilaStr = new StackLink<>();

        pilaStr.push("fondo");
        pilaStr.push("medio");
        pilaStr.push("tope");
        System.out.println(pilaStr);
        System.out.println("top() : " + pilaStr.top());

        System.out.println("pop() : " + pilaStr.pop());
        System.out.println("pop() : " + pilaStr.pop());
        System.out.println("pop() : " + pilaStr.pop());

        System.out.println("¿Vacía? " + pilaStr.isEmpty());

        System.out.println("\n=== Excepción en pila vacía ===");
        try {
            pilaStr.pop();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }

        try {
            pilaStr.top();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }
    }
}