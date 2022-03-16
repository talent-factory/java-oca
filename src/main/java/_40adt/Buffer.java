package _40adt;

import java.util.Iterator;

/**
 * Generelle Beschreibung eines Datenspeichers.
 */
public interface Buffer<T extends Comparable<T>> extends Iterable<T> {

    /**
     * Hinzufügen eins neuen Elementes in der Datenstruktur. Elemente mit dem
     * Wert {@code null} werden nicht akzeptiert.
     *
     * @param element hinzuzufügendes Element
     * @return {@code true}, falls das Element hinzugefügt werden konnte
     */
    boolean add(T element);

    /**
     * Entfernen eines Elements aus der Datenstruktur
     *
     * @return Element aus der Datenstruktur
     */
    T remove();

    /**
     * Hat es Elemente in der Datenstruktur
     *
     * @return {@code true}, falls die Datenstruktur leer ist
     */
    default boolean isEmpty() {
        Iterator<T> iterator = this.iterator();
        return !iterator.hasNext();
    }

    /**
     * Aktuelle Anzahl Elemente in der Datenstruktur.
     *
     * @return aktuelle Grösse der Datenstruktur.
     */
    int size();

    /**
     * Überprüft, ab der gesuchte Wert in der Datenstruktur vorhanden ist.
     *
     * @param element gesuchter Wert
     * @return {@code true}, falls der gesuchte Wert vorhanden ist
     */
    default boolean contains(T element) {
        for (T current : this) {
            if (current.equals(element))
                return true;
        }
        return false;
    }
}
