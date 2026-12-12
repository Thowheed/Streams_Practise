import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FindEven {
    public static void main(String[] args) {

        int [] a = {1, 2, 3, 4, 5, 6};

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);

        String[] array = {"Apple", "Banana", "Cherry"};

        List<String> stringList = Arrays.asList(array);

        List<Integer> even = list.stream().filter((x) -> x%2 == 0).collect(Collectors.toList());

        List<Integer> even1 = Arrays.stream(a).boxed().filter(x -> x%2 == 0).toList();

        System.out.println("even-->"+even);
        System.out.println("even1-->"+even1);





    }
}
