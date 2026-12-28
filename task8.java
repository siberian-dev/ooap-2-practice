import java.util.List;

class Human {
    String name() {
        return "Human";
    }
}

class Professional extends Human {
    @Override
    String name() {
        return "Professional";
    }
}

class SpecialistIT extends Professional {
    @Override
    String name() {
        return "Specialist IT";
    }
}

class Developer extends SpecialistIT {
    @Override
    String name() {
        return "Developer";
    }
}

public class Main {
    // covariant
    public static void nameAll(List<? extends Human> people) {
        for (Human h : people) {
            System.out.println(h.name());
        }

    }

    // contravariant
    public static void addAll(List<? super SpecialistIT> people) {
        people.add(new SpecialistIT());
        people.add(new Developer());
    }
}
