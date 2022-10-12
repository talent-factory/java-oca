package _22generics;

import lombok.Getter;

/**
 * Generic cache storage.
 * @param <T> type to be cached
 */
public class Cache<T> {

    @Getter
    private final T content;

    public Cache(T content) {
        this.content = content;
    }

}
