import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        MyHashMap<String, Integer> map = new MyHashMap<>();
        System.out.println("\nДобавление 8 позиций:\n");

        map.put("Alice", 1);
        map.put("Bob", 2);
        map.put("Charlie", 3);
        map.put("Diana", 4);
        map.put("Eve", 5);
        map.put("Frank", 6);
        map.put("Grace", 7);
        map.put("Henry", 8);

        map.display();

        System.out.println("\nДобавление еще 8 позиций:\n");
        map.put("Ivan", 9);
        map.put("John", 10);
        map.put("Kate", 11);
        map.put("Leo", 12);
        map.put("Mike", 13);
        map.put("Nina", 14);
        map.put("Oliver", 15);
        map.put("Paul", 16);

        map.display();

        System.out.println("\nУдаление 7 позиций:\n");
        map.remove("Ivan");
        map.remove("John");
        map.remove("Kate");
        map.remove("Leo");
        map.remove("Bob");
        map.remove("Eve");
        map.remove("Henry");

        map.display();
    }
}