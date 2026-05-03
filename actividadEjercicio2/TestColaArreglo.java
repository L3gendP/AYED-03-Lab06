package actividadEjercicio2;

import actividad01.ExceptionIsEmpty;

public class TestColaArreglo {
    public static void main(String[] args) {

        ColaArreglo cola = new ColaArreglo(5);

        try {
            cola.enqueue(101);
            cola.enqueue(102);
            cola.enqueue(103);
            cola.enqueue(104);
            cola.enqueue(105);
        } catch (ExceptionIsFull e) {
            System.out.println(e.getMessage());
        }

        try {
            cola.enqueue(106);
        } catch (ExceptionIsFull e) {
        }

        try {
            System.out.println("Atendiendo cliente: " + cola.dequeue());
            System.out.println("Atendiendo cliente: " + cola.dequeue());
        } catch (ExceptionIsEmpty e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Cliente en frente: " + cola.front());
        } catch (ExceptionIsEmpty e) {
            System.out.println(e.getMessage());
        }

        try {
            cola.enqueue(106);
            cola.enqueue(107);
        } catch (ExceptionIsFull e) {
            System.out.println(e.getMessage());
        }

        try {
            while (!cola.isEmpty()) {
                System.out.println("Atendiendo cliente: " + cola.dequeue());
            }
        } catch (ExceptionIsEmpty e) {
            System.out.println(e.getMessage());
        }

        try {
            cola.dequeue();
        } catch (ExceptionIsEmpty e) {
            System.out.println(e.getMessage());
        }
    }
}