import java.util.Scanner;
public class main {
    public static void main(String[] args) {
//        Declare variable
        String name = "";
        Double weight = 0.0;
        double convertedWeight = 0.0;
        int choice;
        Scanner scanner = new Scanner(System.in);

//        Welcome message
        System.out.println("What is your name? ");
        name = scanner.nextLine();
        System.out.printf("Hi %s, Welcome to your weight converter app \n",name);

        System.out.println("1. Convert lbs to kgs: ");
        System.out.println("2. Convert kgs to lbs: ");

        System.out.println("What is your weight? ");
        weight = scanner.nextDouble();
//        Prompt for user choice
        System.out.println("Choose an Option: ");

        choice = scanner.nextInt();

//        Option 1 convert lbs to kgs
        //        Option 2 convert kgs to lbs
//        Else not a valid choice
        if(choice == 1){
            convertedWeight = Math.round(weight/2.20462);
            System.out.printf(" Your Weight converted to kgs is %.2f kgs", convertedWeight);
        } else if (choice == 2) {
            convertedWeight =Math.round(weight*2.20462) ;
            System.out.printf(" Your weight converted to lbs is %.2f lbs", convertedWeight);
        }
        else{
            System.out.println("Not a valid choice");
        }

    }
}
