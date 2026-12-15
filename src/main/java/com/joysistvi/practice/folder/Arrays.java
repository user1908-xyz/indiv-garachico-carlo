package com.joysistvi.practice.folder;

public class Arrays {

    public static void main(String[] args) {

        /* Arrays is a collection of multiple values in a single Variable
            Elements = Are the individual values in an array

            Declaring Arrays

            Declaring with Values:
            datatype identifier[] = {val1, val2, val3};
            String names[] = {"david", "al", "Jas"};

            Declaring without Values:
            datatype identifier[] = new datatype[size];
            String names[] = new String[4];

            Accessing Arrays

            Reading Array Element
            identify[index];
            names[0];

            Assigning Array Element
            identifier[index] = value;
            names[0] = "Jaymar"

            Accessing Array with USER INPUT
            Scanner = new Scanner(System.in);
            names[0] = s.nextLine();
        */
        String userEmail[] = {"David@gmail.com", "Air@gmail.com"};

        String userName[] = {"David", "Air"};

        int password[] = {123,678};

        int i = 0;

        System.out.println("Email       : "+ userEmail[i]);
        System.out.println("Username    : " + userName[i]);
        System.out.println("Password    : " + password[i]);
        System.out.println(i);



    }
}
