package oop;
import java.util.List;

public class GradeCalculator {
    public double average(List<Integer> marks) {
        if (marks == null || marks.isEmpty()) return 0.0;
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.size();
    }
}