package actividadPrioridadColas;

import actividad01.ExceptionIsEmpty;

public class QueueLink<E> {

    private Node<E> front;
    private Node<E> rear;

    public QueueLink() {
        front = null;
        rear  = null;
    }

    public void enqueue(E x) {
        Node<E> nuevo = new Node<>(x);
        if (isEmpty()) {
            front = nuevo;
            rear  = nuevo;
        } else {
            rear.setNext(nuevo);
            rear = nuevo;
        }
    }

    public E dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        E dato = front.getData();
        front = front.getNext();
        if (front == null) rear = null;
        return dato;
    }

    public E front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        return front.getData();
    }

    public boolean isEmpty() {
        return front == null;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<E> actual = front;
        while (actual != null) {
            sb.append(actual.getData());
            if (actual.getNext() != null) sb.append(", ");
            actual = actual.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}