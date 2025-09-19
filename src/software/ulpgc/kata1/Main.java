package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Juan", LocalDate.of(2000, 3, 3));
        System.out.println(person);
    }
}
