package tests.impl;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Builder
public class Dypose{
    private String name;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dypose dypose = (Dypose) o;
        return Objects.equals(name, dypose.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public Dypose(String name){
        this.name=name;
    }

    public Dypose copy(){
        return new Dypose(this.name);
    }
}

