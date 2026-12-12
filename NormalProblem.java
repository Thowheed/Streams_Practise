import java.util.*;

public class NormalProblem {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        list1.add("arshath");
        list1.add("basheer");

        list.add("thowheed");
        list.add("arshath");
        list.add("thowheed");

        list2.addAll(list1);
        list2.addAll(list);

        for(String lists: list){
            System.out.println(list);
        }

        Set<String> set = new HashSet<>(list2);

        System.out.println(set.toString());

//        List<String> a = list2.stream().toList();
        List<String> a = list2.stream().distinct().toList();

        System.out.println("a"+a.toString());


    }
}
