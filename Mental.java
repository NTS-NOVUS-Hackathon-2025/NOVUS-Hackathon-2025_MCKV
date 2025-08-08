import java.util.Scanner;
import java.io.IOException;

public class Mental {
    public static void mentalstate() throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.println("How are you feeling after this incident?");
        System.out.println("1. Very anxious or stressed");
        System.out.println("2. Somewhat worried");
        System.out.println("3. Neutral");
        System.out.print("Enter the number corresponding to your feeling: ");

        int mentalStateChoice = sc.nextInt();
        sc.nextLine(); // consume newline

        String mentalState;
        switch (mentalStateChoice) {
            case 1:
                mentalState = "Very anxious or stressed";
                break;
            case 2:
                mentalState = "Somewhat worried";
                break;
            case 3:
                mentalState = "Neutral";
                break;
            default:
                System.out.println("Invalid choice for mental state. Please run the program again.");
                sc.close();
                return;
        }

        Report.writeToFile("Mental State: " + mentalState);

        if (mentalStateChoice == 1) {
            System.out.print("On a scale of 1-10, how stressed are you right now? ");
        
            int stressLevel = sc.nextInt();
            sc.nextLine(); // consume newline

            Report.writeToFile("Stress level: " + stressLevel);

            if (stressLevel >= 6) {
                System.out.println("\nYOU NEED A COUNSELLOR\n");
                System.out.println("Your nearest counsellor will contact you soon.");
                Report.writeToFile("Student has high anxiety level and needs to talk to a counsellor.");
            }
        }

        System.out.println("Would you like some tips on how to stay safe online and handle these situations? (yes/no)");
        System.out.print("Your answer: ");
        String help = sc.nextLine().trim().toLowerCase();

        if (help.equals("yes")) {
            System.out.println("Here are some tips:");
            System.out.println("- Never share your passwords.");
            System.out.println("- Tell a trusted adult if someone threatens or bullies you.");
            System.out.println("- Keep records of any threats or scams.");
            System.out.println("- Use privacy settings on social media.");
            System.out.println("Remember, your safety and well-being are important.");
        } else {
            System.out.println("That's okay. I'm always here if you want to talk.");
        }

        System.out.println("Take care! You're stronger than you know.");
        sc.close();
    }
}
