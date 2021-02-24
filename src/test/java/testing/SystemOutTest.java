package testing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class SystemOutTest {

    protected final String newline = System.getProperty("line.separator");
    protected ByteArrayOutputStream out;
    private PrintStream oldOut;

    @BeforeEach
    public void setUp() {
        oldOut = System.out;
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    public void tearDown() {
        System.out.flush();
        System.setOut(oldOut); // Restore original OUT
    }
}
