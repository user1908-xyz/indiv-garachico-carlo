package com.joysistvi.s16.discussion;
import java.util.List;
import java.util.ArrayList;

public class ArrayListCars {

    public static void main(String[] args) {

        // Instantiate an Arraylist
        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Lightning Mcqueen");
        cars.add("Tesla");
        cars.add("Porsche");
        cars.add("Ferrari");
        cars.set(4, "Toyota");

        System.out.println(cars);

    }
}
