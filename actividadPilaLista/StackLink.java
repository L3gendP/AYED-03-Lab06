package actividadPilaLista;

import actividad01.ExceptionIsEmpty;

public class StackLink<E> implements Stack<E> {

    private Node<E> top;

    public StackLink() {
        top = null;
    }

    @Override
    public void push(E x) {
        Node<E> nuevo = new Node<>(x);
        nuevo.setNext(top);
        top = nuevo;
    }

    @Override
    public E pop() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Pila vacía");
        E dato = top.getData();
        top = top.getNext();
        return dato;
    }

    @Override
    public E top() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Pila vacía");
        return top.getData();
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("Tope → [");
        Node<E> actual = top;
        while (actual != null) {
            sb.append(actual.getData());
            if (actual.getNext() != null) sb.append(" | ");
            actual = actual.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}