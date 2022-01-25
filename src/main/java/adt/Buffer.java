package adt;

/**
 * Generelle Beschreibung eines Datenspeichers.
 */
public interface Buffer<T> extends Iterable<T> {

    /**
     * Hinzufügen eins neuen Elemets in der Datenstruktur.
     *
     * @param item hinzuzufügendes Element
     */
    void add(T item);

    /**
     * Entfernen eines Elements aus der Datenstruktur
     *
     * @return element aus der Datenstruktur
     */
    T remove();

    /**
     * Hat es elemente in der Datenstruktur
     *
     * @return {@code true}, falls die Datenstruktur leer ist
     */
    boolean isEmpty();

    /**
     * Aktuelle Anzahl element in der Datenstruktur.
     *
     * @return aktuelle Grösse der Datenstruktur.
     */
    int size();

}
