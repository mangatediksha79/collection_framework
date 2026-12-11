import java.util.Stack;

public class StackDemo {

    public static void main(String[] args){
        Stack<Integer>stack=new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("stack:"+stack);
        System.out.println("popped element:"+stack.pop());
        System.out.println("Is empty?:"+stack.empty());
        System.out.println("Search 10:"+stack.search(10));
    }

}
