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
 * This error is used to indicate serious problems with creating, retrieving and manipulating units of measurement objects.
 *
 * <dl>
 * <dt><span class="strong">Implementation Requirements:</span></dt>
 * <dd>This class is intended for use in a single thread. Exception thrown when errors occur during Units of Measurement operations.</dd>
 * </dl>
 *
 * @author <a href="mailto:werner@uom.technology">Werner Keil</a>
 * @version 2.2, Feb 3, 2021
 * @since 2.1
 */
public class MeasurementError extends Error {

    /**
     *
     */
    private static final long serialVersionUID = -412360965273525777L;

    /**
     * Constructs a {@code MeasurementError} with no detail message.
     */
    public MeasurementError() {
        super();
    }

    /**
     * Constructs a {@code MeasurementError} with the specified detail message.
     *
     * @param message the detail message.
     */
    public MeasurementError(final String message) {
        super(message);
    }

    /**
     * Constructs a {@code MeasurementError} with the given cause.
     *
     * @param cause the cause of this exception, or {@code null} if none.
     */
    public MeasurementError(final Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a {@code MeasurementError} with the specified detail message and cause.
     *
     * @param message the detail message.
     * @param cause   the cause, may be {@code null}
     */
    public MeasurementError(final String message, final Throwable cause) {
        super(message, cause);
    }
}
