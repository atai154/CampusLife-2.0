public abstract class PlanItem {

    protected String title;
    protected int daysUntilDue;
    protected int estimatedHours;
    protected boolean completed;

    public PlanItem(String title, int daysUntilDue, int estimatedHours) {
        this.title = title;
        this.daysUntilDue = daysUntilDue;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public abstract boolean isUrgent();

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                "{title='" + title + '\'' +
                ", dueIn=" + daysUntilDue +
                ", estHours=" + estimatedHours +
                ", completed=" + completed +
                '}';
    }
}