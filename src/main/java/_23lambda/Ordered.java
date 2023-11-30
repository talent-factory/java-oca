package _23lambda;

@SuppressWarnings("all")
public interface Ordered<T> extends Comparable<T> {

    default boolean less(T o) {
        return compareTo(o) < 0;
    }

    default boolean greater(T o) {
        return compareTo(o) > 0;
    }

    default boolean equal(T o) {
        return compareTo(o) == 0;
    }

    default boolean lessOrEqual(T o) {
        return compareTo(o) <= 0;
    }

    default boolean greaterOrEqual(T o) {
        return compareTo(o) >= 0;
    }

    default boolean notEqual(T o) {
        return compareTo(o) != 0;
    }

}
