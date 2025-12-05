import java.util.ArrayList;
import java.util.Iterator;

public class RemoveUsingIterator {
    public static void main(String[] args) {

        
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(25);
        numbers.add(30);
        numbers.add(45);
        numbers.add(50);

        
        Iterator<Integer> itr = numbers.iterator();

        
        while (itr.hasNext()) {
            int value = itr.next();

            if (value > 30) {
                itr.remove();  
            }
        }

       
        System.out.println("After removing values > 30:");
        System.out.println(numbers);
    }
}

