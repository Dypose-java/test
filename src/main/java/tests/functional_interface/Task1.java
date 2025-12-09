package tests.functional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;
import java.util.regex.Matcher;

public class Task1 {
    public static <T extends CharSequence> List<T> filter(List<T> list, Predicate<T> stringPredicate) {
        List<T> list1 = new ArrayList<>();
        for (T i : list) {
            stringPredicate.test(i);
            list1.add(i);
        }
        return list1;
    }

    public static <T extends Number> List<T> filterNumber(List<T> list, Predicate<T> predicate) {
        List<T> list1 = new ArrayList<>();
        for (T i : list) {
            if (predicate.test(i)) list1.add(i);
        }
        return list1;
    }

    public static void forEach(List<Integer> list, Consumer<Integer> consumer) {
        for (Integer i : list) {
            consumer.accept(i);
        }
    }

    public static <T extends CharSequence, R extends Number> List<R> map(List<T> list, Function<T, R> function) {
        List<R> list1 = new ArrayList<>();
        for (T t : list) {
            list1.add(function.apply(t));
        }
        return list1;
    }

    public static void addValue(List<? extends CharSequence> listProducer, List<? super CharSequence> listConsumer) {
        for (CharSequence i : listProducer) {
            listConsumer.add(i);
        }
    }
}

@FunctionalInterface
interface Validator {
    <T extends Matcher> boolean validate(T t);
}

class Test {
    public static void main(String[] args) {
    }
}
