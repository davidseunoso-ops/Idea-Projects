import java.util.ArrayList;
import java.util.List;

public class Person {

    private String name;
    private List<Problem> problems;

    public Person(String name) {
        this.name = name;
        this.problems = new ArrayList<>();
    }

    public void addProblem(Problem problem) {
        problems.add(problem);
    }

    public void solveProblem(String problemName) {
        for (Problem eachProblem : problems) {
            if (eachProblem.getName().equalsIgnoreCase(problemName)) {
                eachProblem.solve();
                return;
            }
        }
        throw new IllegalArgumentException("Problem not found");
    }

    public List<Problem> recountUnsolvedProblems() {
        List<Problem> unsolved = new ArrayList<>();

        for (Problem eachProblem : problems) {
            if (!eachProblem.isSolved()) {
                unsolved.add(eachProblem);
            }
        }
        return unsolved;
    }

    public List<Problem> getProblems() {
        return problems;
    }
}
