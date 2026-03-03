import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("OOP Lab", 2, 3));
        items.add(new Assignment("Math Homework", 4, 2));
        items.add(new ExamPreparation("Discrete Math Exam", 5, 10));
        items.add(new ClubEvent("Programming Club Meeting", 1, 1));

        System.out.println("=== All Plan Items ===");
        for (PlanItem item : items) {
            System.out.println(item);
            if (item.isUrgent()) {
                System.out.println("!! URGENT !!");
            }
        }

        int totalHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining estimated hours: " + totalHours);

        System.out.println("\nMarking first item as completed...\n");
        items.get(0).markCompleted();
        System.out.println(items.get(0));

        totalHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nNew remaining estimated hours: " + totalHours);
    }
}