import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();

        // 1 add()

        list.add("Apple");
        list.add("Mango");
        list.add("Banana");
        list.add("Apple");

        System.out.println(list);

        // 2 get()

        System.out.println(list.get(1));

        // 3 set()

        list.set(1,"Orange");
        System.out.println(list);

        // 4 remove();

        list.remove("Banana");
        System.out.println(list);

        // 5 size()

        System.out.println(list.size());

        // 6 contains()

        System.out.println(list.contains("Apple"));

        // 7 indexof()

        System.out.println(list.indexOf("Apple"));

        // 8 lastIndex()

        System.out.println(list.lastIndexOf("Apple"));

        // 9 isEmpty()

        System.out.println(list.isEmpty());

        // 10 loop

        for (String fruit : list){
            System.out.println(fruit);
            {

                System.out.println(fruit);
            }

            // 11 clear()

            list.clear();

            System.out.println(list);

        }
    }
}
