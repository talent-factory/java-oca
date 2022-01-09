package _12recursion.exercise.pp12_2;

/**
 * Programming Projects: PP 12.2
 * <p>
 * A {@code Bag} is a data structure that can be defined as: A {@code Bag} may
 * be empty, or a {@code Bag} may contain an {@code Object} and a {@code Bag}.
 * Identify the base class and the recursive case in this definition. Write a
 * Java class that implements the {@code Bag} structure.
 * <p>
 * Include a methode to add items to the {@code Bag}. Some helper methods may
 * include {@code size()}, which returns the number of elements in the {@code Bag},
 * and {@code isEmpty()}, which returns {@code true} if the {@code Bag} is empty.
 * <p>
 * Use recursion to write a {@code toString()} method that returns a string in
 * the form {@code (1,(2,(3,EMPTY)))}, which describes a {@code Bag} containing the
 * integers 1, 2, and 3. Write a driver program to test the functionality of the
 * {@code Bag}.
 *
 * @author <a href="mailto:daniel@senften.org">Daniel Senften</a>
 */
public class Bag {

    private Object object;
    private Bag bag;

    /**
     * Initialize a bag with the given object.
     *
     * @param object to be added to the bag
     */
    public Bag(Object object) {
        this.object = object;
        bag = new Bag();
    }

    /**
     * Internally (e.g., test cases) used empty argument constructor.
     */
    Bag() {
    }

    /**
     * Is the {@code Bag} empty?
     *
     * @return {@code true} if the bag is empty
     */
    public boolean isEmpty() {
        return object == null;
    }

    /**
     * Returns the size of the current {@code Bag}.
     *
     * @return size of {@code Bag}
     */
    public int size() {
        return (isEmpty()) ? 0 : 1 + bag.size();
    }

    /**
     * Add a new object to the {@code Bag}.
     *
     * @param object to be added
     */
    public void add(Object object) {
        if (isEmpty()) {
            this.object = object;
            bag = new Bag();
        } else {
            bag.add(object);
        }
    }

    /**
     * Returns the contents of the current {@code Bag}.
     *
     * @return String representation of the {@code Bag}
     */
    @Override
    public String toString() {
        return (isEmpty()) ? "EMPTY" : "(" + object + "," + bag + ")";
    }
}
