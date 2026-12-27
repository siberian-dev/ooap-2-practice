import java.util.List;

enum Level {
    EASY, MEDIUM, HARD
}

record Task(Level level) {
}

class LeetCoder {
    String introduce() {
        return "LeetCode Basic";
    }

    String estimate(Task task) {
        return "I can solve any algo task (all i need is time)";
    }
}

// is leetCoder
class LeetCodeEnjoyer extends LeetCoder {
    @Override
    public String introduce() {
        return "LeetCode Enjoyer";
    }

    @Override
    public String estimate(Task task) {
        return switch (task.level()) {
            case EASY -> "Yes, it is easy for me";
            case MEDIUM -> "Yes, i can solve it";
            case HARD -> "No, it's impossible";
        };
    }
}

// is leetCoder
class LeetCodeLegend extends LeetCoder {
    @Override
    public String introduce() {
        return "LeetCode Legend";
    }

    @Override
    public String estimate(Task task) {
        return switch (task.level()) {
            case EASY -> "Are you joking?";
            case MEDIUM -> "Are you joking again?";
            case HARD -> "Yes, i can solve it every day";
        };
    }
}

interface LeetCodersCommunity {
    List<String> getResults(Task task);
}

// has leetCoders
class LeetCodersCommunityImpl implements LeetCodersCommunity {
    // сюда попадают и LeetCodeLegend и LeetCodeEnjoyer как представители LeetCoder
    private final List<LeetCoder> leetCoders;

    LeetCodersCommunityImpl(List<LeetCoder> leetCoders) {
        this.leetCoders = leetCoders;
    }

    // тут как раз и происходит магия динамического связывния, где каждый LeetCoder ведет себя как хочет
    public List<String> getResults(Task task) {
        return leetCoders.stream()
                .map(lc -> task.level() + " | " + lc.introduce() + ": " + lc.estimate(task))
                .toList();
    }

}

public class Main {
    public static void main(String[] args) {
        LeetCodersCommunity community = new LeetCodersCommunityImpl(
                List.of(new LeetCodeLegend(), new LeetCodeEnjoyer())
        );

        // EASY | LeetCode Legend: Are you joking?
        // EASY | LeetCode Enjoyer: Yes, it is easy for me
        community.getResults(new Task(Level.EASY)).forEach(System.out::println);

        // MEDIUM | LeetCode Legend: Are you joking again?
        // MEDIUM | LeetCode Enjoyer: Yes, i can solve it
        community.getResults(new Task(Level.MEDIUM)).forEach(System.out::println);

        // HARD | LeetCode Legend: Yes, i can solve it every day
        // HARD | LeetCode Enjoyer: No, it's impossible
        community.getResults(new Task(Level.HARD)).forEach(System.out::println);
    }
}
