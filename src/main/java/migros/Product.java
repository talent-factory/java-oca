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
import lombok.Data;
import lombok.NonNull;

import java.util.Objects;

/**
 * Allgemeine Definition eines Produktes.
 */
@Data
@SuppressWarnings("all")
public abstract class Product {

    // Eigenschaften

    // Marke des Produktes
    protected Brand brand;

    // Aktueller Preis des Produktes
    protected Money price;


    // Konstruktor

    /**
     * Erstellen eines neuen Produktes, wobei dies immer nur in einer Unterklasse
     * möglich sein wird.
     *
     * @param brand Hersteller des Produktes
     * @param price aktueller Preis
     */
    public Product(Brand brand, Money price) {
        this.brand = brand;
        this.price = price;
    }

    // Methoden

    /**
     * Zwei Produkte sind dann identisch, wenn sich auch vom selen Hersteller
     * stammen. Der Preis ist in diesem Sinne irrelevant.
     *
     * @param other zu vergleichendes Produkt
     * @return TRUE, falls der Hersteller des Produktes identisch ist.
     */
    @Override
    public boolean equals(@NonNull Object other) {
        Product otherProduct = (Product) other;
        return brand.equals(otherProduct.getBrand());
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, price);
    }
}
