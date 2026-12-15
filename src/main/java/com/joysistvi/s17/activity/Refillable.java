package com.joysistvi.s17.activity;

public interface Refillable {

    int MAX_REFILLS = 5;    // public static final by default

    void refill();          // public abstract by default
}