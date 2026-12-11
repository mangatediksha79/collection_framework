import java.util.LinkedList;
import java.util.List;

public class linklist {

    public static void main(String[] args){

        LinkedList<String>List=new LinkedList<>();

        List.add("java");
        System.out.println(List);

        List.add(0,"c++");
        System.out.println(List);

        List.addFirst("python");
        System.out.println(List);

        List.addLast("Android");
        System.out.println(List);

        System.out.println("java");


    }
}
