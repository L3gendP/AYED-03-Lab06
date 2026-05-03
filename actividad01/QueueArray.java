package actividad01;

public class QueueArray<E> implements Queue<E> {

    private E[] array;
    private int front;
    private int rear;
    private int size;

    @SuppressWarnings("unchecked")
    public QueueArray(int n) {
        array = (E[]) new Object[n];
        front = 0;
        rear = -1;
        size = 0;
    }

    @Override
    public void enqueue(E x) {
        if (isFull()) {
            System.out.println("Cola llena");
            return;
        }
        // Avance circular: si rear llega al final, vuelve al inicio
        rear = (rear + 1) % array.length;
        array[rear] = x;
        size++;
    }

    @Override
    public E dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        E elemento = array[front];
        array[front] = null;              // limpia la celda
        front = (front + 1) % array.length; // avance circular
        size--;
        return elemento;
    }

    @Override
    public E front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        return array[front];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == array.length;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % array.length;
            sb.append(array[idx]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}