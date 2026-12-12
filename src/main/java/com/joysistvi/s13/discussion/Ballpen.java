package com.joysistvi.s13.discussion;

public class Ballpen {

        // Data hiding
        private String brand;
        private String color;
        private double pointSize;
        private double weightInGrams;

        // Special Method
        // default constructor
        public Ballpen(String brand, String color, double pointSize, double weightInGrams){
            this.brand = brand;
            this.color = color;
            this.pointSize = pointSize;
            this.weightInGrams = weightInGrams;
        }

        // Setter/mutator method for brand
        public void setBrand(String brand){
            this.brand = brand;
        }

        // getter/accessor method for brand
        public String getBrand(){
            return brand;
        }

        @Override
        public String toString(){
            return "Brand: " + brand + "\n"
                    + "Color: " + color + "\n"
                    + "Point Size" + pointSize + "\n"
                    + "Weight in Grams: " + weightInGrams;
        }
    }

