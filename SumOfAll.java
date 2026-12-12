import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfAll {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};

        Integer[] arr = {1, 2, 3, 4, 5};

        List<Integer> a = Arrays.asList(arr);

        Optional<Integer> sum = a.stream().reduce((x, y) -> x+y);
        Integer sum1 = a.stream().reduce((x, y) -> x+y).orElse(0);

        Integer sum2 = Arrays.stream(array).boxed().reduce((x,y) -> x+y).orElse(0);

        int sum3 = Arrays.stream(array).boxed().reduce((x,y) -> x+y).orElse(0).intValue();

        System.out.println(sum.get());
        System.out.println(sum1);
        System.out.println(sum2);

        System.out.print(sum3);
     }
}
