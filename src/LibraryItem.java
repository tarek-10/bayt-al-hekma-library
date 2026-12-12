public abstract class LibraryItem {
    private final int id;
    private final String title;
    private int borrowerId;
    private final double dailyLateFee;

    public LibraryItem(int id, String title, double dailyLateFee) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id = id;
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }
        this.title = title;
        this.borrowerId = 0;
        if (dailyLateFee < 0) {
            throw new IllegalArgumentException("Daily Late Fee must be positive");
        }
        this.dailyLateFee = dailyLateFee;
    }

    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return title;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public boolean isAvailable() {
        if (borrowerId == 0) {
            return true;
        }
        return false;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0) {
            throw new IllegalArgumentException("borrower ID must be positive");
        }
        if (!isAvailable()) {
            return false;
        }

        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId <= 0) {
            throw new IllegalArgumentException("borrower ID must be positive");
        }
        if (!isAvailable() && borrowerId == memberId) {
            borrowerId = 0;
            return true;
        }
        return false;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days Late must be positive");
        }
        return daysLate * dailyLateFee;
    }

    public abstract String getExtraDetail();

    public abstract String getType();

    public String getSummary() {
        String status;
        if (isAvailable()) {
            status = "Available";
        } else {
            status = "Borrowed by Member ID: " + getBorrowerId();
        }
        return "Type: " + getType() +
                " | ID: " + id +
                " | Title: " + title +
                " | " + getExtraDetail() +
                " | Status : " + status;
    }

}
