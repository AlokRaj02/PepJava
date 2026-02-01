package dsa;

import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {

        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(10);
        ts.add(5);
        ts.add(20);

        System.out.println("TreeSet: " + ts);

        ts.remove(10);

        System.out.println("After remove: " + ts);

        System.out.println("First element: " + ts.first());

        System.out.println("Last element: " + ts.last());
    }
}