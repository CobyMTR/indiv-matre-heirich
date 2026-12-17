package com.joysistvi.s17.discussion;

 import java.util.ArrayList;
 import java.util.List;

public class ArrayListCars {

    public static void main(String[] args) {

        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Lightning Mcqueen");
        cars.add("Tesla");
        cars.add("Porsche");
        cars.add("Ferrari");
        cars.set(4, "Isuzu");
        System.out.println(cars.get(0));

        cars.remove("Tesla");
        cars.remove(0);

        cars.removeAll(cars);
        cars.clear();

        //String car = cars.get(0);
        System.out.println(cars);

        cars.forEach(System.out::println);

        

    }
}
