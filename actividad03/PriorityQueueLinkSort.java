package actividad03;

import actividad01.ExceptionIsEmpty;

public class PriorityQueueLinkSort<E, N extends Comparable<N>>
        implements PriorityQueue<E, N> {

    // ── Nodo interno con dato + prioridad ────────────────────
    class EntryNode {
        E data;
        N priority;

        EntryNode(E data, N priority) {
            this.data     = data;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return "(" + data + ", p=" + priority + ")";
        }
    }

    private Node<EntryNode> first;
    private Node<EntryNode> last;

    public PriorityQueueLinkSort() {
        first = null;
        last  = null;
    }

    // ── enqueue: inserta respetando orden (mayor prioridad → primero) ──

    @Override
    public void enqueue(E x, N pr) {
        Node<EntryNode> nuevo = new Node<>(new EntryNode(x, pr));

        // Lista vacía o nueva prioridad es mayor que la del primero
        if (isEmpty() || pr.compareTo(first.getData().priority) > 0) {
            nuevo.setNext(first);
            first = nuevo;
            if (last == null) last = nuevo;
            return;
        }

        // Buscar posición: insertar después de nodos con prioridad >=
        // y antes del primero con prioridad menor
        Node<EntryNode> actual = first;
        while (actual.getNext() != null &&
               actual.getNext().getData().priority.compareTo(pr) >= 0) {
            actual = actual.getNext();
        }

        nuevo.setNext(actual.getNext());
        actual.setNext(nuevo);

        // Si se insertó al final, actualizar last
        if (nuevo.getNext() == null) {
            last = nuevo;
        }
    }

    // ── dequeue: elimina el de mayor prioridad (siempre el primero) ──

    @Override
    public E dequeue() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola de prioridad vacía");
        E dato = first.getData().data;
        first = first.getNext();
        if (first == null) last = null;
        return dato;
    }

    // ── front: retorna el de mayor prioridad ─────────────────

    @Override
    public E front() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola de prioridad vacía");
        return first.getData().data;
    }

    // ── back: retorna el de menor prioridad ──────────────────

    @Override
    public E back() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Cola de prioridad vacía");
        return last.getData().data;
    }

    // ── isEmpty ───────────────────────────────────────────────

    @Override
    public boolean isEmpty() {
        return first == null;
    }

    // ── toString: muestra la lista ordenada ──────────────────

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<EntryNode> actual = first;
        while (actual != null) {
            sb.append(actual.getData());
            if (actual.getNext() != null) sb.append(" -> ");
            actual = actual.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}