package Practice;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Amit");
        students.add("Neha");
        students.add("Priya");

        System.out.println("Initial List: " + students);

        students.add("Suresh");
        System.out.println("After Adding: " + students);

        students.remove("Amit");
        System.out.println("After Removing: " + students);

        students.set(1, "Kiran");
        System.out.println("After Updating: " + students);

        students.remove(2);
        System.out.println("After Deleting by Index: " + students);
    }
}