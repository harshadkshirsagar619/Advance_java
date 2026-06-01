package CollectionExample;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapDemo {
    public static void main(String[] args) {

        Map<Integer,String> maps = new HashMap<Integer,String>();
        maps.put(1,"Harshad");
        maps.put(2,"Charlie");
        maps.put(3,"Mike");
        maps.put(4,"Bob");
        maps.put(5,"Alice");

        System.out.println("Map : "+maps);
        Set<Integer> set = maps.keySet();
        for (Integer s : set)
        {
            String values = maps.get(s);
            System.out.println();
            System.out.println("values : "+values);
        }

    }
}
