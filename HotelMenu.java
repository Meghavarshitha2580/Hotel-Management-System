import java.util.*;
import java.io.*;

public class HotelMenu {

    static Scanner sc = new Scanner(System.in);

    static String customerName;
    static String phoneNumber;

    static String[] cartItems = new String[50];
    static int[] cartQty = new int[50];
    static int[] cartPrice = new int[50];

    static int cartCount = 0;
    static double total = 0;
    static boolean oldCustomer = false;

    public static void main(String[] args) throws Exception {

        System.out.println("=========================================");
        System.out.println("      WELCOME TO MEGHA'S RESTAURANT");
        System.out.println("=========================================");

        System.out.print("Enter Your Name : ");
        customerName = sc.nextLine();

        System.out.print("Enter Phone Number : ");
        phoneNumber = sc.nextLine();

        checkCustomer();

        int choice;

        do {

            System.out.println("\n=========== MAIN MENU ===========");
            System.out.println("1. Veg");
            System.out.println("2. Non Veg");
            System.out.println("3. Generate Bill");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    vegMenu();
                    break;

                case 2:
                    nonVegMenu();
                    break;

                case 3:
                    bill();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice!=4);

    }

    static void checkCustomer() throws Exception{

        File file = new File("customers.txt");

        if(!file.exists())
            file.createNewFile();

        Scanner read = new Scanner(file);

        while(read.hasNextLine()){

            String num = read.nextLine();

            if(num.equals(phoneNumber)){
                oldCustomer = true;
                break;
            }
        }

        read.close();

        if(oldCustomer){

            System.out.println("\nWelcome Back " + customerName);
            System.out.println("You will receive 30% Discount.");

        }else{

            System.out.println("\nWelcome New Customer!");

            FileWriter fw = new FileWriter(file,true);
            fw.write(phoneNumber+"\n");
            fw.close();

        }

    }

        static void vegMenu() {

        while (true) {

            System.out.println("\n========== VEG MENU ==========");

            System.out.println("1. Veg Fried Rice      ₹150");
            System.out.println("2. Gobi Fried Rice     ₹170");
            System.out.println("3. Mushroom Rice       ₹190");
            System.out.println("4. Veg Noodles         ₹160");
            System.out.println("5. Paneer Manchurian   ₹200");
            System.out.println("6. Back");

            System.out.print("Enter Choice : ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    addItem("Veg Fried Rice",150);
                    break;

                case 2:
                    addItem("Gobi Fried Rice",170);
                    break;

                case 3:
                    addItem("Mushroom Rice",190);
                    break;

                case 4:
                    addItem("Veg Noodles",160);
                    break;

                case 5:
                    addItem("Paneer Manchurian",200);
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

    static void nonVegMenu() {

    while (true) {

        System.out.println("\n======= NON VEG MENU =======");

        System.out.println("1. Chicken Fried Rice   ₹220");
        System.out.println("2. Chicken Noodles      ₹230");
        System.out.println("3. Chicken Biryani      ₹260");
        System.out.println("4. Mutton Biryani       ₹320");
        System.out.println("5. Fish Fry             ₹280");
        System.out.println("6. Back");

        System.out.print("Enter Choice : ");

        int ch = sc.nextInt();

        switch (ch) {

            case 1:
                addItem("Chicken Fried Rice", 220);
                break;

            case 2:
                addItem("Chicken Noodles", 230);
                break;

            case 3:
                addItem("Chicken Biryani", 260);
                break;

            case 4:
                addItem("Mutton Biryani", 320);
                break;

            case 5:
                addItem("Fish Fry", 280);
                break;

            case 6:
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }
}

    static void addItem(String item,int price){

        System.out.print("Enter Quantity : ");

        int qty = sc.nextInt();

        cartItems[cartCount] = item;

        cartQty[cartCount] = qty;

        cartPrice[cartCount] = price;

        total += qty * price;

        cartCount++;

        System.out.println(item + " Added Successfully.");

    }
        static void bill() {

        if(cartCount==0){

            System.out.println("\nNo Items Added To Cart.");

            return;

        }

        System.out.println("\n===========================================");
        System.out.println("         MEGHA'S RESTAURANT");
        System.out.println("===========================================");

        System.out.println("Customer Name  : " + customerName);
        System.out.println("Phone Number   : " + phoneNumber);

        System.out.println("-------------------------------------------");

        System.out.printf("%-25s %-5s %-8s\n","Item","Qty","Amount");

        System.out.println("-------------------------------------------");

        for(int i=0;i<cartCount;i++){

            int amount = cartQty[i] * cartPrice[i];

            System.out.printf("%-25s %-5d ₹%-8d\n",
                    cartItems[i],
                    cartQty[i],
                    amount);

        }

        System.out.println("-------------------------------------------");

        double discount = 0;

        if(oldCustomer){

            discount = total * 0.10;

        }

        double finalAmount = total - discount;

        System.out.println("Total Amount      : ₹" + total);
        System.out.println("Discount (10%)    : ₹" + discount);
        System.out.println("Final Amount      : ₹" + finalAmount);

        payment(finalAmount);

    }

    static void payment(double amount){

        System.out.println("\n========== PAYMENT ==========");

        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Cash");

        System.out.print("Choose Payment Method : ");

        int pay = sc.nextInt();

        switch(pay){

            case 1:

                System.out.println("\nUPI ID : megharestaurant@upi");

                System.out.println("[ QR CODE ]");

                System.out.println("Payment Successful.");

                break;

            case 2:

                System.out.println("Processing Card Payment...");

                System.out.println("Payment Successful.");

                break;

            case 3:

                System.out.println("Please Pay ₹"+amount+" At Counter.");

                System.out.println("Payment Successful.");

                break;

            default:

                System.out.println("Invalid Payment Method.");

                return;

        }

        thankYou();

    }

    static void thankYou(){

        System.out.println("\n********************************************");

        System.out.println("       THANK YOU FOR VISITING");

        System.out.println("          MEGHA'S RESTAURANT");

        System.out.println();

        System.out.println("Customer : " + customerName);

        System.out.println("Phone    : " + phoneNumber);

        if(oldCustomer){

            System.out.println("\nWe are happy to see you again!");

        }else{

            System.out.println("\nHope to see you again!");

        }

        System.out.println("\nVisit Again!");

        System.out.println("********************************************");

    }
}