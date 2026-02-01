import java.util.LinkedHashMap;
import java.util.Map;

public class LinkHashMap {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");
        map.put(2, "Orange");

        System.out.println(map);

        System.out.println(map.get(3));
        System.out.println(map.containsKey(1));
        System.out.println(map.containsValue("Apple"));

        System.out.println(map.keySet());
        System.out.println(map.values());

        for (Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }

        String searchValue = "Orange";
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            if (e.getValue().equals(searchValue)) {
                System.out.println(e.getKey());
            }
        }

        map.remove(1);
        System.out.println(map);

        System.out.println(map.size());
        System.out.println(map.isEmpty());

        map.clear();
        System.out.println(map);
    }
}
