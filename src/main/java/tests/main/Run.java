package tests.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Run {
    public static void main(String[] args) {
        Printer printer = new Printer(null, 1);
    }

}
class Printer{
    private String t;
    private int print;
    public <T extends CharSequence> Printer(T t,int print) {
        this.t=t.toString();
        this.print=print;
    }
}


class Repository<T> extends Dao<T> {
    public  void print(T t){
        System.out.println(t);
    }
}

class Dao<T> implements Test<T> {
    private List<T> bd = new ArrayList<>();

    @Override
    public T getFirst() {
        return bd.getFirst();
    }

    @Override
    public List<T> getAll() {
        return bd;
    }

    @Override
    public T findByValue(Object value) {
        return bd.stream().filter(find -> find.equals(value)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Обьект не найден"));
    }

    public void addObject(T t) {
        bd.add(t);
    }

    public void addObjects(T... ts) {
        bd.addAll(Arrays.stream(ts).toList());
    }
}

interface Test<T> {
    T getFirst();

    List<T> getAll();

    T findByValue(Object value);
}