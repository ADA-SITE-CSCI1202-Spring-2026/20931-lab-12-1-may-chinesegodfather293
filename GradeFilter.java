import java.util.HashMap;
@FunctionalInterface
interface GradeRule {
    boolean test(int grade);
}
public class GradeFilter {
    public static void main(String[] args) {
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Ali", 85);
        grades.put("Leyla", 92);
        grades.put("Murad", 55);
        grades.put("Nigar", 70);
        grades.put("Kamran", 40);
        // ===== TODO 1 =====
        // Create passedRule lambda.
        GradeRule passedRule = grade -> grade >= 50;
        // ===== TODO 2 =====
        // Create excellentRule lambda.
        GradeRule excellentRUle = grade -> grade >= 85;
        System.out.println("Passed students:");
        for (var entry : grades.entrySet()) {
            if (passedRule.test(entry.getValue())) {
                System.out.println(entry.getKey());
            }
        }
        System.out.println("\nExcellent students:");
        for (var entry : grades.entrySet()) {
            if (excellentRUle.test(entry.getValue())) {
                System.out.println(entry.getKey());
            }
        }
}
}