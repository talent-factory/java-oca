package graphics.v4;

import lombok.Getter;

/**
 * Speichert den aktuellen Zustand des Compositums.
 */
@SuppressWarnings("MethodDoesntCallSuperMethod")
public class CompositumState implements Cloneable {

    @Getter
    private final Compositum content;

    /**
     * Erstellt ein neues Zustandsobjekt des Editors.
     *
     * @param content aktueller Zustand
     */
    public CompositumState(Compositum content) {
        this.content = content;
    }

    /**
     * Erstellt eine exakte Kopie des kompletten Compositum
     *
     * @return Kopie des Compositums
     */
    public CompositumState clone()  {
        return new CompositumState(content.clone());
    }
}
