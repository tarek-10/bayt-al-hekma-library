public class DVD extends LibraryItem {
    private final int durationInMinutes;

    public DVD(int id, String title, int durationInMinutes) {
        super(id, title, 1);
        if (durationInMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be Greater Than Zero!");
        }
        this.durationInMinutes = durationInMinutes;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationInMinutes + " Minutes";
    }

    @Override
    public String getType() {
        return "DVD";
    }
}
