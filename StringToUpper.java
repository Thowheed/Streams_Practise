import java.util.Arrays;
import java.util.List;

public class StringToUpper {

    public static void main(String[] args) {
        List<String> arr = Arrays.asList("apple", "banana", "cherry");

        List<String> newList = arr.stream().map(String::toUpperCase).toList();

        System.out.println(newList);
    }
}
