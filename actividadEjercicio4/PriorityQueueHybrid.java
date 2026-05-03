package actividadEjercicio4;

import actividad01.ExceptionIsEmpty;

public class PriorityQueueHybrid<E, V extends Comparable<V>> {

    private SortedQueueLink<E, V>[] queues;
    private int levels;

    @SuppressWarnings("unchecked")
    public PriorityQueueHybrid(int levels) {
        this.levels = levels;
        queues = new SortedQueueLink[levels];
        for (int i = 0; i < levels; i++) {
            queues[i] = new SortedQueueLink<>();
        }
    }

    public void enqueue(E x, int priority, V value) {
        if (priority < 0 || priority >= levels) {
            System.out.println("Prioridad fuera de rango (0 a " + (levels - 1) + ")");
            return;
        }
        queues[priority].enqueue(x, value);
    }

    public E dequeue() throws ExceptionIsEmpty {
        for (int i = levels - 1; i >= 0; i--) {
            if (!queues[i].isEmpty()) {
                return queues[i].dequeue();
            }
        }
        throw new ExceptionIsEmpty("Cola híbrida vacía");
    }

    public E front() throws ExceptionIsEmpty {
        for (int i = levels - 1; i >= 0; i--) {
            if (!queues[i].isEmpty()) {
                return queues[i].front();
            }
        }
        throw new ExceptionIsEmpty("Cola híbrida vacía");
    }

    public boolean isEmpty() {
        for (int i = 0; i < levels; i++) {
            if (!queues[i].isEmpty()) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = levels - 1; i >= 0; i--) {
            sb.append("Nivel ").append(i).append(": ")
              .append(queues[i].toString()).append("\n");
        }
        return sb.toString();
    }
}