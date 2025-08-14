import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        double amount;
        double tickets = 10.00;
        double cash;
        double total;
        double change;

        System.out.print("Hello and Welcome! Please enter your name: ");
        name = scanner.nextLine();
        if (name.isEmpty()){
            System.out.println("You did not enter your name.");
            return;
        }

        System.out.print("Hello " + name + ":) What is your age?: ");
        age = scanner.nextInt();
        if (age < 18) {
            System.out.println("Sorry, you must be 18 years of age or older to purchase a ticket:(");
            return;
        }

        System.out.print("How many tickets do you want?: ");
        amount = scanner.nextDouble();

        total = tickets * amount;

        System.out.printf("Your total is: $%.2f\n", total);

        System.out.print("Please insert cash amount: $");
        cash = scanner.nextDouble();

        change = cash - total;
        if (cash < total){
            System.out.println("\nInsufficient funds. Please try again");
            return;
        }


        System.out.println("\n------------Receipt--------------");
        System.out.println("\n***Thank you for your purchase***");
        System.out.println("\n    Your change is: $" + change);
        System.out.println("\n    Please come back soon:)");
        System.out.println("\n--------------END----------------");

        scanner.close();


    }
}