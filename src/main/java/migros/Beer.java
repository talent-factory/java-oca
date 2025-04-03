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
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.util.Date;

@SuppressWarnings("all")
public class Beer extends Food {

    @Getter
    @Setter
    private int amount;

    private final BeerType beerType;

    /**
     * Ein helles Standardbier.
     *
     * @param brand Hersteller des Bieres
     * @param price aktueller Preis
     */
    public Beer(Brand brand, Money price) {
        this(brand, BeerType.BRIGHT, price);
    }

    /**
     * Dieser Konstruktor wird in in den Testfällen benötigt.
     *
     * @param brand Hersteller
     */
    protected Beer(Brand brand) {
        this(brand, BeerType.BRIGHT, new Money());
    }

    public Beer(Brand brand, BeerType beerType, Money price) {
        super(brand, price, new Date());
        this.beerType = beerType;
    }

    /**
     * Zwei Bier sind dann identisch, wenn sowohl der Hersteller, als auch die
     * Menge identisch ist.
     *
     * @param other zu vergleichendes Produkt
     * @return TRUE, falls beide Biere identisch (Hersteller/Menge) sind
     */
    @Override
    public boolean equals(@NotNull Object other) {
        Beer otherBeer = (Beer) other;
        return amount == otherBeer.amount &&
                brand == otherBeer.brand &&
                beerType == otherBeer.beerType;
    }

}
