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

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }

        if (!(o instanceof HashCodeAndEquals that)) {
            return false;
        }

        return new EqualsBuilder()
                .append(this.id, that.id)
                .append(this.title, that.title)
                .append(this.author, that.author)
                .isEquals();

        // You can also use reflection of the EqualsBuilder class.
        // return EqualsBuilder.reflectionEquals(this, that);
    }

    public int hashCode() {
//        return new HashCodeBuilder()
//                .append(id)
//                .append(title)
//                .append(author)
//                .toHashCode();

        // Or even use the simplest method using reflection below.
        return HashCodeBuilder.reflectionHashCode(this);
    }
}
