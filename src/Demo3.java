import java.util.ArrayList;
import java.util.List;

public class Demo3 {
    public static void main(String[] args){
        List<String> source = List.of("A","B","C");
        ArrayList<String> list = new ArrayList<>(source);
        list.add("D");
        System.out.println("Copied list:"+list);

    }
}
