package graphics.v4;

import java.util.Stack;

/**
 * Verwaltung der Zustände unseres Editor.
 */
public class History {

    private final Stack<CompositumState> states = new Stack<>();

    /**
     * Hinzufügen eines neuen Editor-Zustandes.
     *
     * @param state neuer Zustand des Editors
     */
    public void push(final CompositumState state) throws CloneNotSupportedException {
        states.add(state.clone());
    }

    /**
     * Liefert das letzte Element und löscht es gleichzeitig aus
     * der <i>History</i>.
     *
     * @return liefert das letzte Element der <i>History</i>
     */
    public CompositumState pop() {
        return states.pop();
    }
}
