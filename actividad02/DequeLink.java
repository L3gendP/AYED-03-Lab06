package actividad02;

import actividad01.ExceptionIsEmpty;

public class DequeLink<E> implements Deque<E> {

    private Node<E> first;
    private Node<E> last;

    public DequeLink() {
        first = null;
        last = null;
    }

    // ── Inserciones ─────────────────────────────────────────

    @Override
    public void addFirst(E x) {
        Node<E> nuevo = new Node<>(x);
        if (isEmpty()) {
            first = nuevo;
            last  = nuevo;
        } else {
            nuevo.setNext(first);
            first = nuevo;
        }
    }

    @Override
    public void addLast(E x) {
        Node<E> nuevo = new Node<>(x);
        if (isEmpty()) {
            first = nuevo;
            last  = nuevo;
        } else {
            last.setNext(nuevo);
            last = nuevo;
        }
    }

    // ── Eliminaciones ────────────────────────────────────────

    @Override
    public E removeFirst() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Deque vacío");
        E dato = first.getData();
        first = first.getNext();
        if (first == null)   // quedó vacío
            last = null;
        return dato;
    }

    @Override
    public E removeLast() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Deque vacío");
        E dato = last.getData();
        if (first == last) {  // un solo elemento
            first = null;
            last  = null;
        } else {
            // recorrer hasta el penúltimo
            Node<E> actual = first;
            while (actual.getNext() != last) {
                actual = actual.getNext();
            }
            actual.setNext(null);
            last = actual;
        }
        return dato;
    }

    // ── Consultas ────────────────────────────────────────────

    @Override
    public E getFirst() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Deque vacío");
        return first.getData();
    }

    @Override
    public E getLast() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Deque vacío");
        return last.getData();
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }

    // ── Mostrar ──────────────────────────────────────────────

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<E> actual = first;
        while (actual != null) {
            sb.append(actual.getData());
            if (actual.getNext() != null) sb.append(" <-> ");
            actual = actual.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}