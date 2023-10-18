/*
 * Released under MIT License
 *
 * Copyright (©) 2023 Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */
package javax.measure;

/**
 * Signals that a problem of some sort has occurred due to the impossibility of constructing a converter between two units. For example, the
 * multiplication of offset units are usually units not convertible to their {@linkplain Unit#getSystemUnit() system unit}.
 *
 * @author <a href="mailto:jean-marie@dautelle.com">Jean-Marie Dautelle</a>
 * @author <a href="mailto:werner@uom.technology">Werner Keil</a>
 * @version 1.0, Aug 8, 2016
 */
public class UnconvertibleException extends MeasurementException {
    /**
     * For cross-version compatibility.
     */
    private static final long serialVersionUID = -4623551240019830166L;

    /**
     * Constructs a {@code UnconvertibleException} with the given message.
     *
     * @param message the detail message, or {@code null} if none.
     */
    public UnconvertibleException(final String message) {
        super(message);
    }

    /**
     * Constructs a {@code UnconvertibleException} with the given cause.
     *
     * @param cause the cause of this exception, or {@code null} if none.
     */
    public UnconvertibleException(final Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a {@code UnconvertibleException} with the given message and cause.
     *
     * @param message the detail message, or {@code null} if none.
     * @param cause   the cause of this exception, or {@code null} if none.
     */
    public UnconvertibleException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
