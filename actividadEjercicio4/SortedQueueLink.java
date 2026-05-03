package actividadEjercicio4;

import actividad01.ExceptionIsEmpty;

public class SortedQueueLink<E, V extends Comparable<V>> {

    private Node<EntryNode<E, V>> front;
    private Node<EntryNode<E, V>> rear;

    public SortedQueueLink() {
        front = null;
        rear  = null;
    }

    public void enqueue(E x, V value) {
        Node<EntryNode<E, V>> nuevo = new Node<>(new EntryNode<>(x, value));

        if (isEmpty() || value.compareTo(front.getData().value) < 0) {
            nuevo.setNext(front);
            front = nuevo;
            if (rear == null) rear = nuevo;
            return;
        }

        Node<EntryNode<E, V>> actual = front;
        while (actual.getNext() != null &&
               actual.getNext().getData().value.compareTo(value) <= 0) {
            actual = actual.getNext();
        }

        nuevo.setNext(actual.getNext());
        actual.setNext(nuevo);

        if (nuevo.getNext() == null) rear = nuevo;
    }

    public E dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        E dato = front.getData().data;
        front = front.getNext();
        if (front == null) rear = null;
        return dato;
    }

    public E front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola vacía");
        return front.getData().data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "vacío";
        StringBuilder sb = new StringBuilder();
        Node<EntryNode<E, V>> actual = front;
        while (actual != null) {
            sb.append(actual.getData());
            if (actual.getNext() != null) sb.append(" -> ");
            actual = actual.getNext();
        }
        return sb.toString();
    }
}
