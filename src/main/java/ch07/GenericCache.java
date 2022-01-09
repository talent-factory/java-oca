package ch07;

import lombok.Getter;

public class GenericCache<T> {

    @Getter
    private final T content;

    public GenericCache(T content) {
        this.content = content;
    }

}
