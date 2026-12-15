package com.joysistvi.s16.discussion;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class ArrayListColorGame {
    public static void main(String[] args) {
        List<String> dice = new ArrayList<>();
        dice.add("Yellow");
        dice.add("Blue");
        dice.add("Green");
        dice.add("White");
        dice.add("Pink");
        dice.add("Red");

        for (int i = 0; i < 3; i++){
            Collections.shuffle(dice);
            System.out.println(dice.get(0));
        }

    }
}
