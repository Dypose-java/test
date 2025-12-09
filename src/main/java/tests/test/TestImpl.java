package tests.test;

import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

// 1. Интерфейс Deposit с ID типа ID (отдельный тип для идентификатора)
interface Deposit<ID> {
    ID getId();
}

// 2. Реализация с конкретными типами ID и Name
@ToString
class DepositImpl implements Deposit<Long> {
    private Long id;
    private String name;

    public DepositImpl(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

// 3. Исправленный DaoBank - работает с любым Deposit<ID>
class DaoBank<D extends Deposit<?>> {
    private List<D> list = new ArrayList<>();

    public void add(D deposit) {
        list.add(deposit);
    }

    public List<D> getAll() {
        return new ArrayList<>(list); // defensive copy
    }

    // Исправлен getFirst()
    public D getFirst() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }
        return list.get(0);
    }

    // Исправлен findById - используем правильный тип
    public Optional<D> findById(Object id) {
        return list.stream()
                .filter(d -> Objects.equals(d.getId(), id))
                .findFirst();
    }
}

class test {
    public static void main(String[] args) {
        DaoBank<DepositImpl> depositDaoBank = new DaoBank<DepositImpl>();
        depositDaoBank.add(new DepositImpl(1L,"name"));
        depositDaoBank.add(new DepositImpl(2L,"name"));
        Optional<DepositImpl> byId = depositDaoBank.findById(1L);
    }
}