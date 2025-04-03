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

package migros;

import _03class.currency.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FridgeTest {

    // Deklarieren des zu testenden Objektes
    private Fridge fridge;
    private final Beer bud = new Beer(Brand.BUDWEISER);

    @BeforeEach
    void setUp() {
        fridge = new Fridge();
    }

    @Test
    void contains() {
        Beer beer = new Beer(Brand.BUDWEISER, new Money(2.5));
        fridge.add(beer);

        assertTrue(fridge.contains(bud));
    }

    @Test
    @DisplayName("1x3dl Budweiser, 1x3dl Feldschlösschen)")
    void count() {
        Beer beer1 = new Beer(Brand.BUDWEISER, new Money(2.5));
        beer1.setAmount(3);

        fridge.add(beer1);
        assertEquals(1, fridge.count(beer1));

        Beer beer2 = new Beer(Brand.FELDSCHLOESSCHEN, new Money());
        beer2.setAmount(3);
        fridge.add(beer2);
        assertEquals(1, fridge.count(beer2));
    }

    @Test
    @DisplayName("1x3dl Bier (Budweiser)")
    void count1() {
        Beer beer = new Beer(Brand.BUDWEISER, new Money());
        beer.setAmount(3);

        fridge.add(beer);
        assertEquals(1, fridge.count(beer));
    }

    @Test
    @DisplayName("2x3dl Budwiser")
    void count2() {
        Beer beer1 = new Beer(Brand.BUDWEISER, new Money());
        beer1.setAmount(3);

        Beer beer2 = new Beer(Brand.BUDWEISER, new Money());
        beer2.setAmount(3);

        fridge.add(beer1);
        fridge.add(beer2);

        assertEquals(2, fridge.count(beer1));
    }

    @Test
    @DisplayName("1x3dl Budweiser, 1x5dl Budweiser)")
    void count3() {
        Beer beer1 = new Beer(Brand.BUDWEISER, new Money(2.5));
        beer1.setAmount(3);

        fridge.add(beer1);
        assertEquals(1, fridge.count(beer1));

        Beer beer2 = new Beer(Brand.BUDWEISER, new Money());
        beer2.setAmount(5);
        fridge.add(beer2);
        assertEquals(1, fridge.count(beer2));
    }

    @Test
    @DisplayName("1x3dl Feldschlösschen/Hell, 1x3dl Feldschlösschen/Hell")
    void count4() {
        Beer beer1 = new Beer(Brand.FELDSCHLOESSCHEN, new Money(2.5));
        beer1.setAmount(3);

        fridge.add(beer1);
        assertEquals(1, fridge.count(beer1));

        Beer beer2 = new Beer(Brand.BUDWEISER, new Money());
        beer2.setAmount(5);
        fridge.add(beer2);
        assertEquals(1, fridge.count(beer2));
    }
}
