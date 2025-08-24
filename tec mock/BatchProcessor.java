import java.util.Scanner;

class Batchtwo {
    String name;
    String id;
    String mobileNo;

    public Batchtwo(String name, String id, String mobileNo) {
        this.name = name;
        this.id = id;
        this.mobileNo = mobileNo;
    }

    public void printAllAttributes() {
        System.out.println("Name: " + this.name);
        System.out.println("ID: " + this.id);
        System.out.println("Mobile No: " + this.mobileNo);
    }

    // public void printSelectedAttributes() {
    //     System.out.println("Name: " + this.name);
    //     System.out.println("Mobile No: " + this.mobileNo);
    // }
}

 class BatchProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter details for Student 1:");
        System.out.print("Name: ");
        String s1Name = sc.nextLine();
        System.out.print("ID: ");
        String s1Id = sc.nextLine();
        System.out.print("Mobile No: ");
        String s1MobileNo = sc.nextLine();
        Batchtwo s1 = new Batchtwo(s1Name, s1Id, s1MobileNo);

        System.out.println("\nEnter details for Student 2:");
        System.out.print("Name: ");
        String s2Name = sc.nextLine();
        System.out.print("ID: ");
        String s2Id = sc.nextLine();
        System.out.print("Mobile No: ");
        String s2MobileNo = sc.nextLine();
        Batchtwo s2 = new Batchtwo(s2Name, s2Id, s2MobileNo);

        System.out.println("\nEnter details for Student 3:");
        System.out.print("Name: ");
        String s3Name = sc.nextLine();
        System.out.print("ID: ");
        String s3Id = sc.nextLine();
        System.out.print("Mobile No: ");
        String s3MobileNo = sc.nextLine();
        Batchtwo s3 = new Batchtwo(s3Name, s3Id, s3MobileNo);

        System.out.println("\nEnter batch to print (1 or 2):");
        int batchChoice = sc.nextInt();

        if (batchChoice == 1) {
            System.out.println("\n--- Batch 1 Details ---");
            System.out.println("Student 1:");
            s1.printAllAttributes();
            System.out.println("\nStudent 2:");
            s2.printAllAttributes();
            System.out.println("\nStudent 3:");
            s3.printAllAttributes();
        } else if (batchChoice == 2) {
            System.out.println("\n--- Batch 2 Details (Name and Mobile No) ---");
            System.out.println("Student 1:");
            s1.printSelectedAttributes();
            System.out.println("\nStudent 3:");
            s3.printSelectedAttributes();
        } else {
            System.out.println("Invalid batch choice.");
        }

        sc.close();
    }
}