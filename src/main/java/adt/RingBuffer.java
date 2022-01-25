package adt;

import lombok.NonNull;

/**
 * Implementation eines RungBuffers
 */
public class RingBuffer {

    private final Integer[] queue;
    private int first = 0;
    private int next = 0;

    /** Aktuelle Anzahl gespeicherter Elemente */
    private int queueSize;

    public RingBuffer() {
        this(1_000);
    }

    public RingBuffer(Integer size) {
        queue = new Integer[size];
    }

    /**
     * Hinzufügen eines neuen Elements in unsere FIFO Queue.
     *
     * @param value hinzuzufügendes Element
     */
    public boolean add(@NonNull Integer value) {
        if (queueSize < size()) {
            queueSize++;
            queue[next] = value;
            next = (next + 1) % size();
            return true;
        }
        return false;
        // TODO Warteschlange implementieren oder aktuelle Queue vergrössern
    }

    /**
     * Entfernen des nächsten Elemenst aus unserer FIFO Queue.
     *
     * @return entferntes Element
     */
    public Integer remove() {
        Integer result = null;
        if (!isEmpty()) {
            queueSize--;
            result = queue[first];
            first = (first + 1) % size();
        }
        return result;
    }

    public boolean isEmpty() {
        return first == next;
    }

    /**
     * Maximale Grösse unserer FIFO Queue
     *
     * @return Grösse der Queue
     */
    public Integer size() {
        return queue.length;
    }
}
