import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

class Employee {
    String name;
    int age;

    Employee(String name,int age){
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class EvenOrOdd {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

//        {even=4, odd=5}

//        Map<String, Long> result = arr.stream()
//                .collect(Collectors.groupingBy(
//                        n -> n % 2 == 0 ? "even" : "odd", // Group by even or odd
//                        Collectors.counting() // Count the occurrences
//                ));

        Map<String,Long> mappedList = arr.stream()
                .collect(Collectors.groupingBy(
                x -> x % 2 == 0 ? "even" : "odd",Collectors.counting()
        ));

        System.out.println(mappedList.toString());

        List<Employee> arrayList = Arrays.asList(new Employee("Alice", 30),
                new Employee("Bob", 40),new Employee("Charlie",  35));

        //average age of people

        OptionalDouble result = arrayList.stream()
                .mapToInt(Employee::getAge)  // Convert to IntStream to get ages
                .average();  // Calculate the average age


        if (result.isPresent()) {
            System.out.println("Average age: " + result.getAsDouble());
        } else {
            System.out.println("No data available.");
        }

        Map<String,Double> data = arrayList.stream().collect(Collectors.groupingBy(
                emp -> emp.age > 35 ? "Old" : "Young",
                Collectors.averagingDouble(Employee::getAge)));

        System.out.println(data);
    }
}
