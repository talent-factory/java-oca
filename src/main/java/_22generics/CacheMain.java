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

package _22generics;

import _09inheritance.Programmer;

import java.time.LocalDate;

@SuppressWarnings("java:S106")
public class CacheMain {

    public static void main(String[] args) {
        Cache<Integer> genericInteger = new Cache<>(4711);
        System.out.println(genericInteger.getContent());

        Cache<String> genericString = new Cache<>("Senften");
        System.out.println(genericString.getContent());

        LocalDate birthdate = LocalDate.now().minusYears(23);
        Cache<Programmer> programmerCache = new Cache<>(new Programmer("Daniel", "Senften", birthdate));
        System.out.println(programmerCache.getContent());
    }
}
