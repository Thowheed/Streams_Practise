import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LargestNum {

    public static void main(String[] args) {

        List<Integer> arr = Arrays.asList(10, 20, 5, 40, 15);

        Integer largeSum = arr.stream().mapToInt(x ->x).max().orElse(0);

        System.out.println(largeSum);

    }
}
