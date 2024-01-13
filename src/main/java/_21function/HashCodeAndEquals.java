/*
 * Released under MIT License
 *
 * Copyright (©) 2024. Daniel Senften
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

package _21function;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import java.io.Serializable;

public class HashCodeAndEquals implements Serializable {

    private final Long id;
    private final String title;
    private final String author;

    public HashCodeAndEquals(Long id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @SuppressWarnings("UnnecessaryLocalVariable")
    public static void main(String[] args) {
        HashCodeAndEquals book1 = new HashCodeAndEquals(1L, "Spring Boot in Action", "Craig Walls");
        HashCodeAndEquals book2 = new HashCodeAndEquals(2L, "Docker in Action", "Jeff Nickoloff");
        HashCodeAndEquals book3 = book1;

        System.out.format("book1.hashCode() = %12d%n", book1.hashCode());
        System.out.format("book2.hashCode() = %12d%n", book2.hashCode());
        System.out.format("book3.hashCode() = %12d%n", book3.hashCode());
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     *
     * @param o the reference object with which to compare
     * @return {@code true} if this object is the same as the o argument; {@code false} otherwise
     */
    public boolean equals(Object o) {

        if (o == this) {
            return true;
        }

        if (!(o instanceof HashCodeAndEquals that)) {
            return false;
        }

        // Vergleichen aller gewünschten Eigenschaften
//        return new EqualsBuilder()
//                .append(this.id, that.id)
//                .append(this.title, that.title)
//                .append(this.author, that.author)
//                .isEquals();

        // Hier nutzen wir das Reflection API
        return EqualsBuilder.reflectionEquals(this, that);
    }

    /**
     * Returns a hash code value for the object. This method is used to compute the hash
     * code for an instance of the class in which it is defined. It should consistently
     * return the same hash code value for any two objects of the class that are equal
     * according to the equals(Object) method. The general contract of hashCode() is:
     * <p>
     * - Whenever it is invoked on the same object more than once within the same
     *   execution of a Java application, the hashCode method must consistently return
     *   the same integer, provided no information used in equals() comparisons on the
     *   object is modified. This integer need not remain consistent from one execution
     *   of an application to another execution of the same application.
     * - If two objects are equal according to the equals(Object) method, then calling
     *   the hashCode method on each of the two objects must produce the same integer
     *   result.
     * - It is not required that if two objects are unequal according to the
     *   equals(Object) method, then calling the hashCode method on each of the two
     *   objects must produce distinct integer results. However, the programmer should
     *   be aware that producing distinct integer results for unequal objects may
     *   improve the performance of hash tables.
     * <p>
     * This implementation of hashCode uses the Apache Commons Lang HashCodeBuilder class
     * to generate a hash code value. It ensures that all the desired properties of the
     * object are included in the hash code calculation and provides a consistent hash
     * code value for objects of the class. The HashCodeBuilder uses reflection to access
     * the object's fields and calculates the hash code based on their values.
     *
     * @return the hash code value for the object
     */
    public int hashCode() {

        // Hinzufügen aller gewünschten Eigenschaften
//        return new HashCodeBuilder()
//                .append(id)
//                .append(title)
//                .append(author)
//                .toHashCode();

        // Hier nutzen wir das Reflection API
        return HashCodeBuilder.reflectionHashCode(this);
    }
}
