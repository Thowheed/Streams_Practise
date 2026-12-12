import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
public class SumOfIntegers{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:: ");
        int size = sc.nextInt();

        List<Integer> sum = new ArrayList();
        for(int i = 0;i<size;i++){
            System.out.println("Enter the array:: ");
            Scanner integer = new Scanner(System.in);
            int value = integer.nextInt();
            sum.add(value);
        }
        // List<Integer> sum = Arrays.asList(1,2,3,4,5,6);

        Optional<Integer> result = sum.stream().reduce((a,b) -> a+b);

        System.out.println("result==>"+ result.get());
    }
}