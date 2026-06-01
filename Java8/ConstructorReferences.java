package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ConstructorReferences {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ConstructorReferences(String name)
    {
        this.name=name;
    }

}
class  Test{
    public static void main(String[] args) {
        List<String> name = Arrays.asList("Alice","Bob","Mike","Chaelie","Joe");

        //name.stream().map(x -> new ConstructorReferences(x)).collect(Collectors.toList());

        List<ConstructorReferences> c = name.stream().map(ConstructorReferences::new).collect(Collectors.toList());

    }

}
