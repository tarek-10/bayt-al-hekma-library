public abstract class Member {
    private final int membershipId;
    private String name;
    private int borrowedCount = 0;
    private final int borrowingLimit;

    public Member(int membershipId, String name, int borrowingLimit) {
        if (membershipId <= 0) {
            throw new IllegalArgumentException("\"Membership ID must be positive\"");
        }
        this.membershipId = membershipId;
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("\"name can't be null  or Blank\"");
        }
        this.name = name;
        if (borrowingLimit <= 0) {
            throw new IllegalArgumentException("\"Borrowing limit must be positive\"");
        }
        this.borrowingLimit = borrowingLimit;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public boolean canBorrow() {
        if (borrowedCount < borrowingLimit) {
            return true;
        }
        return false;
    }

    public void addBorrowed() {
        if(canBorrow()) {
            borrowedCount++;
        }
    }

    public void removeBorrowed() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    public abstract String getType();

    public String getExtraDetail() {
        return "";
    }

    public String getSummary() {
        return "Type: " + getType() +
                " | ID: " + membershipId +
                " | Name: " + name +
                " | " + getExtraDetail() +
                " | Borrowed Count / Borrowing Limit : " + borrowedCount + "/" + borrowingLimit;
    }

}
