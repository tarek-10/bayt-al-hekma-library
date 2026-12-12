import java.util.Scanner;

public class Main {
    public static void displayMenu() {
        System.out.println("====================================");
        System.out.println("     BAYT AL HEKMA LIBRARY");
        System.out.println("====================================");
        System.out.println("1. Add Item");
        System.out.println("2. Register Member");
        System.out.println("3. Display Items");
        System.out.println("4. Display Members");
        System.out.println("5. Borrow Item");
        System.out.println("6. Return Item");
        System.out.println("0. Exit");
        System.out.println("====================================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice = 0;
        do {
            displayMenu();
            System.out.println("Please enter your choice");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addItem(sc, library);
                    break;
                case 2:
                    registerMember(sc, library);
                    break;

                case 3:
                    library.displayItems();
                    break;

                case 4:
                    library.displayMembers();
                    break;

                case 5:
                    borrowItem(sc, library);
                    break;

                case 6:
                    returnItem(sc, library);
                    break;

                case 0:
                    System.out.println("Thank you for using Bayt Al Hekma Library!");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;


            }
        } while (choice != 0);

    }


    private static void addItem(Scanner sc, Library library) {
        System.out.println("Choose Item Type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        LibraryItem item = null;

        switch (type) {
            case 1:
                System.out.print("Enter Author: ");
                String author = sc.nextLine();
                item = new Book(id, title, author);
                break;

            case 2:
                System.out.print("Enter Issue Number: ");
                int issueNumber = sc.nextInt();
                item = new Magazine(id, title, issueNumber);
                break;

            case 3:
                System.out.print("Enter Duration in Minutes: ");
                int duration = sc.nextInt();
                item = new DVD(id, title, duration);
                break;

            default:
                System.out.println("Invalid item type");
                return;
        }

        if (library.addItem(item)) {
            System.out.println("Item added successfully!");
            System.out.println(item.getSummary());
        }
    }

    private static void registerMember(Scanner sc, Library library) {
        System.out.println("Choose Memeber Type:");
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();

        Member member = null;
        switch (type) {
            case 1:
                int grade;

                do {
                    System.out.print("Enter Student Grade (1-12): ");
                    grade = sc.nextInt();

                    if (grade < 1 || grade > 12) {
                        System.out.println("Invalid grade. Please enter 1-12.");
                    }

                } while (grade < 1 || grade > 12);

                member = new Student(id, name, grade);
                break;
            case 2:
                System.out.println("Enter Teacher Department: ");
                String department;

                do {
                    System.out.print("Enter Teacher Department Name not null or blamk: ");
                    department = sc.nextLine();
                } while (department.isBlank());

                member = new Teacher(id, name, department);
                break;
            default:
                System.out.println("Invalid member type");
                return;
        }
        if (member != null && library.registerMember(member)) {
            System.out.println("Member registered successfully!");
            System.out.println(member.getSummary());
        }

    }

    private static void borrowItem(Scanner sc, Library library) {
        System.out.println("Enter Member ID: ");
        int id = sc.nextInt();
        System.out.println("Enter your Item ID: ");
        int itemId = sc.nextInt();
        boolean isBorrowed = library.borrowItem(id, itemId);
        if (isBorrowed) {
            System.out.println("Item borrowed successfully!");
        } else {
            System.out.println("Failed to borrow item.");
        }
    }

    private static void returnItem(Scanner sc, Library library) {
        System.out.println("Enter Member ID: ");
        int id = sc.nextInt();
        System.out.println("Enter your Item ID: ");
        int itemId = sc.nextInt();
        System.out.println("Enter number of late days: ");
        int lateDays = sc.nextInt();
        double lateFee = library.returnItem(id, itemId, lateDays);
        if (lateFee == 0) {
            System.out.println("Item Returned successfully without Fee!");
        } else if (lateFee > 0) {
            System.out.println("Item  return Your Fee:" + lateFee);
        } else {
            System.out.println("Failed to return!");
        }

    }
}