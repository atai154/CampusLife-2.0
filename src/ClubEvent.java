public class ClubEvent extends PlanItem {

    public ClubEvent(String title, int daysUntilDue, int estimatedHours) {
        super(title, daysUntilDue, estimatedHours);
    }

    @Override
    public boolean isUrgent() {
        return daysUntilDue <= 1 && !completed;
    }
}