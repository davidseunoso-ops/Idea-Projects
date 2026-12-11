public class Main {
    public static void main(String[] args) {
        Person person = new Person("Tunde");

        Problem problem1 = new Problem("House rent", ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Java assignment", ProblemType.EDUCATION);
        Problem problem3 = new Problem("Slow laptop", ProblemType.TECHNICAL);

        person.addProblem(problem1);
        person.addProblem(problem2);
        person.addProblem(problem3);

        person.solveProblem("Java assignment");

        System.out.println("Unsolved problems: " + person.recountUnsolvedProblems());
    }
}
