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
package javax.measure.format;

import javax.measure.MeasurementException;

/**
 * Signals that an error has been reached unexpectedly while parsing.
 *
 * @author Werner Keil
 * @version 1.1, March 27, 2018
 * @since 2.0
 */
@SuppressWarnings("unused")
public class MeasurementParseException extends MeasurementException {

    /**
     * For cross-version compatibility.
     */
    private static final long serialVersionUID = 2727457045794254852L;

    /**
     * The zero-based character position in the string being parsed at which the error was found while parsing.
     *
     * @serial
     */
    private int position;

    /**
     * The original input data.
     */
    private CharSequence data;

    /**
     * Constructs a MeasurementParseException with the specified detail message, parsed text and index. A detail message is a String that describes
     * this particular exception.
     *
     * @param message    the detail message
     * @param parsedData the parsed text, should not be null
     * @param position   the position where the error was found while parsing.
     */
    public MeasurementParseException(String message, CharSequence parsedData, int position) {
        super(message);
        this.data = parsedData;
        this.position = position;
    }

    /**
     * Constructs a MeasurementParseException with the parsed text and offset. A detail message is a String that describes this particular exception.
     *
     * @param parsedData the parsed text, should not be null
     * @param position   the position where the error is found while parsing.
     */
    public MeasurementParseException(CharSequence parsedData, int position) {
        this("Parse Error", parsedData, position);
    }

    /**
     * Constructs a MeasurementParseException with the specified cause.
     *
     * @param cause the root cause
     */
    public MeasurementParseException(Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a MeasurementParseException with the specified detail message.
     *
     * @param message the detail message
     */
    public MeasurementParseException(String message) {
        super(message);
    }

    /**
     * Returns the position where the error was found.
     *
     * @return the position of the error
     */
    public int getPosition() {
        return position;
    }

    /**
     * Returns the string that was being parsed.
     *
     * @return the parsed string, or {@code null}, if {@code null} was passed as input.
     */
    public String getParsedString() {
        if (data == null) {
            return null;
        }
        return data.toString();
    }
}
