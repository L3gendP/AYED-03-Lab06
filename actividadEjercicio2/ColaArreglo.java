package actividadEjercicio2;

import actividad01.ExceptionIsEmpty;

public class ColaArreglo {

    private int[] array;
    private int front;
    private int rear;
    private int size;

    public ColaArreglo(int capacidad) {
        array = new int[capacidad];
        front = 0;
        rear  = -1;
        size  = 0;
    }

    public void enqueue(int cliente) throws ExceptionIsFull {
        if (isFull())
            throw new ExceptionIsFull("Cola llena");
        rear = (rear + 1) % array.length;
        array[rear] = cliente;
        size++;
    }

    public int dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        int cliente = array[front];
        front = (front + 1) % array.length;
        size--;
        return cliente;
    }

    public int front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        return array[front];
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull()  { return size == array.length; }
}