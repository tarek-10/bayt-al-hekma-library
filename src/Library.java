public class Library {
    private LibraryItem[] items = new LibraryItem[10];
    private Member[] members = new Member[10];

    private int itemCount = 0;
    private int memberCount = 0;

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Item cannot be null");
            return false;
        }
        if (itemCount >= items.length) {
            System.out.println("Library catalogue is full");
            return false;
        }
        for (int i = 0; i < itemCount; i++) {
            if (item.getId() == items[i].getId()) {
                System.out.println("Item ID already exists");
                return false;
            }
        }
        items[itemCount] = item;
        itemCount++;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Member cannot be null");
            return false;
        }
        if (memberCount >= members.length) {
            System.out.println("Member register is full");
            return false;
        }
        for (int i = 0; i < memberCount; i++) {
            if (member.getMembershipId() == members[i].getMembershipId()) {
                System.out.println("Member ID already exists");
                return false;
            }
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member not found");
            return false;
        }

        if (item == null) {
            System.out.println("Item not found");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Item is not available");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Member can't borrow");
            return false;
        }
        if (!item.borrowBy(memberId)) {
            System.out.println("Failed to borrow item");
            return false;
        }

        member.addBorrowed();
        return true;
    }


    public double returnItem(int memberId, int itemId, int daysLate) {

        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member not found");
            return -1;
        }

        if (item == null) {
            System.out.println("Item not found");
            return -1;
        }

        if (daysLate < 0) {
            System.out.println("Days late cannot be negative");
            return -1;
        }

        if (item.isAvailable()) {
            System.out.println("Item is already available");
            return -1;
        }

        if (item.getBorrowerId() != memberId) {
            System.out.println("This member doesn't own this item");
            return -1;
        }

        double lateFee = item.calculateLateFee(daysLate);

        if (!item.returnBy(memberId)) {
            System.out.println("Failed to return item");
            return -1;
        }

        member.removeBorrowed();
        return lateFee;
    }


    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items available");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members available");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }

}
