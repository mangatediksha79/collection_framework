import java.util.ArrayList;

public class Demo4 {
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add(null);
        boolean r = fruits.add("kiwi");
        System.out.println(fruits);
        System.out.println("Returned:"+r);
    }
}
