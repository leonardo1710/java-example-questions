package at.ac.hcw.q22_method_references;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/** Question 22: method references and their four kinds. */
public class Main {

    public static void main(String[] args) {
        List<Person> people = new ArrayList<>(List.of(
                new Person("Clara", 30), new Person("Anna", 25), new Person("Ben", 35)));

        System.out.println("=== 1. Same behaviour, three ways: anonymous class -> lambda -> method reference ===");
        // a) anonymous class (see question 24)
        Comparator<Person> byAge1 = new Comparator<Person>() {
            @Override
            public int compare(Person a, Person b) {
                return Person.compareByAge(a, b);
            }
        };
        // b) lambda, the parameters are only passed on
        Comparator<Person> byAge2 = (a, b) -> Person.compareByAge(a, b);
        // c) method reference, the shortest form for "just call this method"
        Comparator<Person> byAge3 = Person::compareByAge;

        people.sort(byAge1);
        System.out.println("  anonymous class  -> " + people);
        people.sort(byAge2);
        System.out.println("  lambda           -> " + people);
        people.sort(byAge3);
        System.out.println("  method reference -> " + people);

        System.out.println();
        System.out.println("=== 2. Reference to a static method   ClassName::staticMethod ===");
        Function<String, Integer> parse = Integer::parseInt; // same as s -> Integer.parseInt(s)
        System.out.println("  parse.apply(\"42\") + 1 -> " + (parse.apply("42") + 1));

        System.out.println();
        System.out.println("=== 3. Reference to an instance method of a specific object   object::method ===");
        Greeter greeter = new Greeter("Hello");
        Function<String, String> greet = greeter::greet; // same as name -> greeter.greet(name)
        System.out.println("  greet.apply(\"Anna\") -> " + greet.apply("Anna"));
        List<String> names = new ArrayList<>(List.of("clara", "Anna", "ben"));
        System.out.println("  names.forEach(System.out::println) prints:");
        names.forEach(System.out::println); // System.out is the specific object, same as s -> System.out.println(s)

        System.out.println();
        System.out.println("=== 4. Reference to an instance method of ANY object of a type   ClassName::instanceMethod ===");
        // The FIRST parameter becomes the object the method is called on
        Function<String, String> upper = String::toUpperCase; // same as s -> s.toUpperCase()
        System.out.println("  upper.apply(\"anna\") -> " + upper.apply("anna"));
        names.sort(String::compareToIgnoreCase); // same as (a, b) -> a.compareToIgnoreCase(b)
        System.out.println("  names sorted        -> " + names);
        people.sort(Comparator.comparing(Person::getName)); // same as p -> p.getName()
        System.out.println("  people by name      -> " + people);

        System.out.println();
        System.out.println("=== 5. Reference to a constructor   ClassName::new ===");
        Function<String, Person> createPerson = Person::new; // same as name -> new Person(name)
        Supplier<List<Person>> createList = ArrayList::new;  // same as () -> new ArrayList<>()
        List<Person> newPeople = createList.get();
        newPeople.add(createPerson.apply("Dora"));
        System.out.println("  newPeople -> " + newPeople);

        // The referenced method must fit the functional interface:
        // Function<String, Integer> wrong = String::toUpperCase;
        //   -> error: incompatible types: bad return type in method reference
        //             String cannot be converted to Integer
    }
}
