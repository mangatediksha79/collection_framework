import java.util.ArrayList;

public class Arraylistt {
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();

       list.add(101);
       list.add(102);
       list.add(104);
       list.add(103);
       list.add(105);


        System.out.println(list);

        System.out.println(list.size());

        System.out.println(list.remove(2));

        System.out.println(list);

    }
}
