package tests.task.task2;

import java.util.List;

public class Calculate<T extends Number> {
    public double sum(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
}

class MaxFinder {
    public static <T extends Comparable<T>> T findMax(T[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("пидорас");
        T max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0)
                max = arr[i];
        }
        return max;
    }
}

class SumList {
    public static <T extends Number> double sumList(List<T> list) {
        return list.stream().mapToDouble(Number::doubleValue).sum();
    }
}

class Copy {
    public static <T> void copy(List<? extends T> ex, List<? super T> su) {
        for (int i = 0; i < ex.size(); i++) {
            su.add(i, ex.get(i));
        }
    }

    public static void main(String[] args) {

    }

}

