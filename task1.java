import java.util.List;

enum Level {
    EASY, MEDIUM, HARD
}

record Task(Level level) {
}

interface LeetCoder {
    String introduce();
    String estimate(Task task);
}

// is leetCoder
class LeetCodeEnjoyer implements LeetCoder {
    public String introduce() {
        return "LeetCode Enjoyer";
    }

    public String estimate(Task task) {
        return switch (task.level()) {
            case EASY -> "Yes, it is easy for me";
            case MEDIUM -> "Yes, i can solve it";
            case HARD -> "No, it's impossible";
        };
    }
}

// is leetCoder
class LeetCodeLegend implements LeetCoder {
    public String introduce() {
        return "LeetCode Legend";
    }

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
    private final List<LeetCoder> leetCoders;

    LeetCodersCommunityImpl(List<LeetCoder> leetCoders) {
        this.leetCoders = leetCoders;
    }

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

        community.getResults(new Task(Level.EASY)).forEach(System.out::println);
        community.getResults(new Task(Level.MEDIUM)).forEach(System.out::println);
        community.getResults(new Task(Level.HARD)).forEach(System.out::println);
    }
}
