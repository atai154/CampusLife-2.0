public class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int daysUntilDue, int estimatedHours) {
        super(title, daysUntilDue, estimatedHours);
    }

    @Override
    public boolean isUrgent() {
        return daysUntilDue <= 5 && !completed;
    }
}