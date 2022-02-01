package _09inheritance.exercise.pp9_1;
//********************************************************************
//  MonetaryCoin.java       Author: Lewis/Loftus
//
//  Solution to Programming Project 9.1 
//********************************************************************

import _05conditionals.Coin;

public class MonetaryCoin extends Coin {
    private int value;

    //-----------------------------------------------------------------
    //  Sets up a coin with a value.
    //-----------------------------------------------------------------
    public MonetaryCoin(int money) {
        super();
        value = money;
    }

    //-----------------------------------------------------------------
    //  Returns the current value of the coin.
    //-----------------------------------------------------------------
    public int getValue() {
        return value;
    }

    //-----------------------------------------------------------------
    //  Sets the value of the coin.
    //-----------------------------------------------------------------
    public void setValue(int money) {
        value = money;
    }

    //-----------------------------------------------------------------
    //  Returns a description of this coin as a string.
    //-----------------------------------------------------------------
    public String toString() {
        String result = super.toString();
        result += "\t" + value;
        return result;
    }
}
