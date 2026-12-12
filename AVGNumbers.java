import java.util.Arrays;
import java.util.List;

public class AVGNumbers {

    public static void main(String[] args) {
        List<Integer> NumberValue = Arrays.asList(1, 2, 3, 4, 5, 6);
        double average = new AVGNumbers().convertNum(NumberValue);
        System.out.println(average);
        Double sqAvgOfNum = new AVGNumbers().converHighAvg(NumberValue);
        System.out.println("sqAvgOfNum===>" + sqAvgOfNum);
    }

    public double convertNum(List<Integer> digit) {
        double value = digit.stream().mapToInt(e -> e).average().getAsDouble();
        return value;
    }

    public Double converHighAvg(List<Integer> digit) {
        Double value = digit.stream().mapToInt(e -> e * e).filter(e -> e > 10).average().getAsDouble();
        return value;

    }

}