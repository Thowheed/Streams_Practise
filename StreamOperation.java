import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamOperation {
    public static void main(String[] args) {
        List<EmployeeData> employees = employeeList();

        //get all employee name

        List<String> empName = new ArrayList<>();

        for (EmployeeData emp : employees) {
            empName.add(emp.getName());
        }

        System.out.println(empName.toString());

        //with stream

        Stream<EmployeeData> str = employees.stream();

        //intermediate operation.
//        map returns a stream consisting of the results applying the given function to the
//       element of streams
        //to conclude stream pipeline we need terminal method
        // we use toList and it was introduced in j 16
        List<String> result = str.map(emp -> emp.getName()).toList();
        //before java 16
//        str.map(emp -> emp.getName()).collect(Collectors.toList());

        System.out.println(result.toString());

        //filter employee name < 25

//        //this gives error
//        List<String> resultAge = str.filter(x -> x.getAge() <25)
//                .map(x -> x.getName()).toList();

        List<String> resultAge = employees.stream()
                .filter(x -> x.getAge() < 25) // intermediate operation
                .map(EmployeeData::getName) // intermediate opereation
                .toList(); // terminal operation

        System.out.println("resultAge==>" + resultAge);

        // printing all year of passed out

        List<Integer> resultYear = employees.stream()
                .map(EmployeeData::getYearOfPassing)
                .distinct()
//                .skip(1)
//                .limit(1)
                .toList();

        //forEach is terminal operation

        employees.stream()
                .map(EmployeeData::getYearOfPassing)
                .distinct()
                .forEach(System.out::println); // terminal operation
        //only one terminal operation is called but n number of intermediate operations can be called

        System.out.println("resultYear==>" + resultYear);

        //get count of employees salary greater than 20k

        Map<String, Long> resultValue = employees.stream()
                .filter(x -> x.getSalary() > 20000)
                .collect(Collectors.groupingBy(x -> x.getSalary() > 20000 ? "salary" : "", Collectors.counting()));

        long resultCount = employees.stream()
                .filter(x -> x.getSalary() > 20000)
                .count(); // terminal operation and its returning long

        System.out.println("resulValue" + resultValue + "resultCount" + resultCount);

        //Get first 3 employee objects

        List<EmployeeData> threeEmployee = employees.stream()
                .limit(3) //intermediate operation
                .toList();
        System.out.println("threeEmployee" + threeEmployee.toString());

        //ignore first three employees

//        List<EmployeeData> skipThree =
                employees.stream()
                .skip(3)
//                .toList()
                .forEach(System.out::println);

                //anyMatch()
                // verify any emplyee < 20

                boolean anyMatch = employees.stream().anyMatch(x -> x.getAge() <30);
                System.out.println(anyMatch);

//                allmatch
                //verify every employee join after 2010

                boolean allmatch = employees.stream().allMatch(e -> e.getYearOfPassing()>2010);
                System.out.println("allmatch"+ allmatch);

                //nomatch
                boolean nomatch = employees.stream().noneMatch(e -> e.getName().equals("Arshath"));
                System.out.println("noMatch"+nomatch);
    }

    public static List<EmployeeData> employeeList() {
        List<EmployeeData> employeeData = new ArrayList<>();

        employeeData.add(new EmployeeData(1, "Thowheed", 24, "M", "Software Developer", 2022, 20000));
        employeeData.add(new EmployeeData(2, "Sarah", 29, "F", "HR Manager", 2019, 25000));
        employeeData.add(new EmployeeData(3, "John", 35, "M", "Data Scientist", 2018, 18000));
        employeeData.add(new EmployeeData(4, "Emma", 28, "F", "Marketing Specialist", 2020, 10000));
        employeeData.add(new EmployeeData(5, "Michael", 32, "M", "Software Engineer", 2017, 50000));
        employeeData.add(new EmployeeData(6, "Sophia", 27, "F", "UI/UX Designer", 2021, 40000));
        employeeData.add(new EmployeeData(7, "James", 30, "M", "Product Manager", 2016, 60000));
        employeeData.add(new EmployeeData(8, "Olivia", 26, "F", "Content Writer", 2023, 35000));
        employeeData.add(new EmployeeData(9, "Daniel", 31, "M", "DevOps Engineer", 2019, 48000));
        employeeData.add(new EmployeeData(10, "Isabella", 29, "F", "QA Engineer", 2020, 39000));

        return employeeData;
    }
}
