package tests.contract;

import java.util.List;
import java.util.function.Consumer;

public interface People {
    public abstract String getUser();
    List<String> getUsers();
    Consumer<List<String>> getAll();
}
