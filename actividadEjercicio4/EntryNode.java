package actividadEjercicio4;

public class EntryNode<E, V extends Comparable<V>> {
    E data;
    V value;

    public EntryNode(E data, V value) {
        this.data  = data;
        this.value = value;
    }

    @Override
    public String toString() {
        return "(" + data + "," + value + ")";
    }
}