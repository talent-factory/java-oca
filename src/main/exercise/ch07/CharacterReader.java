package ch07;

import java.io.IOException;

public class CharacterReader {

    public Character getNext() throws IOException {
        char ch = (char) System.in.read();
        return ch;
    }

}
