package adt;

import java.util.AbstractList;
import java.util.ArrayList;

public class SortedList<T> extends AbstractList<T> {

    private final ArrayList<T> list = new ArrayList<T>();

    // Note that add(E e) in AbstractList is calling this one
    @Override
    public void add(int position, T e) {
        list.add(e);
        list.sort(null);
    }

    @Override
    public T get(int i) {
        return list.get(i);
    }

    @Override
    public int size() {
        return list.size();
    }

}
