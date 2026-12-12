import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Practise {


    public static void main(String[] args) {
        List<EmployeeData> employeeList = employeeList();

//        Find all people with a salary greater than 50,000.

        List<EmployeeData> salGreater = employeeList.stream()
                .filter(data -> data.getSalary() > 50000).toList();

        System.out.println("salGreater==>" + salGreater);

//        Get a list of names of all people from the "Engineering" department.

        List<EmployeeData> engDept = employeeList.stream()
                .filter(data -> data.getDepartment().equals("Software Engineer")).toList();

        System.out.println("engDept"+engDept);

//        Check if there is anyone from the "HR" department.

        boolean hrDept = employeeList.stream()
                .anyMatch(x -> x.getDepartment().equals("HR"));

        System.out.println("hrDept=>"+hrDept);

//        Get a list of IDs for all people who graduated after 2020.

        List<Integer> gradFilter = employeeList.stream()
                .filter(data -> data.getYearOfPassing() >2020)
                .map(EmployeeData::getId)
                .toList();

        System.out.println("gradFilter==>"+gradFilter);
    }

    public static List<EmployeeData> employeeList() {
        List<EmployeeData> employeeData = new ArrayList<>();

        employeeData.add(new EmployeeData(1, "Thowheed", 24, "M", "Software Engineer", 2022, 20000));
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
