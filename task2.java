enum Level {
    EASY, MEDIUM, HARD
}

record AlgoTask(Level level) {
}

record SystemDesignTask(Level level) {
}

class LeetCoder {
    public String introduce() {
        return "LeetCode Basic";
    }

    public String estimateAlgo(AlgoTask task) {
        return "I can solve any algo task (all i need is time)";
    }
}

// specialisation
class LeetCodeLegend extends LeetCoder {
    @Override
    public String introduce() {
        return "LeetCode Legend";
    }

    @Override
    public String estimateAlgo(AlgoTask task) {
        return switch (task.level()) {
            case EASY -> "Are you joking?";
            case MEDIUM -> "Are you joking again?";
            case HARD -> "Yes, i can solve it every day";
        };
    }
}

// extension
class LeetCodeSystemDesigner extends LeetCoder {

    public String estimateSystemDesign(SystemDesignTask task) {
        return "I can solve any system design task (all i need is time)";
    }

}
