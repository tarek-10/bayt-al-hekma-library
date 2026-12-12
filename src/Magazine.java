public class Magazine extends LibraryItem {
    private final int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title, 0.25);
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be greater than 0");
        }

        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}
