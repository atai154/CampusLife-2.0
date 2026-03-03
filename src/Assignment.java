public class Assignment extends PlanItem {

    public Assignment(String title, int daysUntilDue, int estimatedHours) {
        super(title, daysUntilDue, estimatedHours);
    }

    @Override
    public boolean isUrgent() {
        return daysUntilDue <= 2 && !completed;
    }
}