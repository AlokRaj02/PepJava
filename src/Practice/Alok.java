package linkList;

import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.HashSet;

public class Alok {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        map.put(4, "Four");

        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);

        try {
            FileWriter fw = new FileWriter("collections.txt", true);

            for (int n : list) {
                fw.write(n + " ");
            }

            fw.write("\n");

            for (int key : map.keySet()) {
                fw.write(key + " " + map.get(key) + "\n");
            }

            for (int n : set) {
                fw.write(n + " ");
            }

            fw.write("\n");
            fw.close();

            System.out.println("Done");
        } catch (IOException e) {
            System.out.println("Error");
        }
    }
}
