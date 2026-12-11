import java.util.ArrayList;
import java.util.List;

public class Demo2 {
        public static void main(String[] args) {

            ArrayList<Integer> list = new ArrayList<>(50);
            list.add(10);
            list.add(20);
            System.out.println("List: " + list);
            System.out.println("Size (not capacity): " + list.size());
        }
}
