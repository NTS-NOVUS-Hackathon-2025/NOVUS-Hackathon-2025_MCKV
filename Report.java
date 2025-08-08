import java.util.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
class Report
{
    static Report ob=new Report();
    public static void fire()
    {
        System.out.println("Enter the crisis scenarios:\n1.Intruder\n2.Fire\n3.Earthquake");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        awareness aware=new awareness();
        
        System.out.println();
        System.out.println();
        System.out.println();
        if(a==1)
        {
            System.out.println("Your Nearest Police is informed.\nIt will reach within 15 mins.\nPolice Station Number: +91 033-5356-4563");
            aware.awareness();
        }
        else if(a==2)
        {
            System.out.println("Your Nearest Fire Forces is informed.\nIt will reach within 15 mins.\n Number: +91 033-9796-8363");
             aware.awareness();
        }
        else if(a==3)
        {
            
        }
        else
        {
            System.out.println("Wrong Input ");
        }
    }
    public static void writeToFile(String text) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("StudentInfo.txt", true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    public static void teachercomplain()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Teacher's Name:");
        ob.writeToFile("Enter Teacher's Name:");
        String tname=sc.nextLine();
        ob.writeToFile(tname);
        System.out.println("Write the Report Against the teacher:");
        String st=sc.nextLine();
        ob.writeToFile("\n"+st);
    }
    public static void Scamreport()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Hello! I'm here to listen and support you.");
        System.out.println("Enter the type of scam \n1.Phishing\n2.Identity Theft\n3.Malware Attacks \n4.Online Frauds\n5.Data Breaches\n6.Bully,thread or violence");
        int a=sc.nextInt();
        String ft;String bullyinp="no";
        switch (a) {
            case 1:
                ft = "Phishing";
                break;
            case 2:
                ft = "Identity Theft";
                break;
            case 3:
                ft = "Malware Attack";
                break;
            case 4:
                ft = "Online Fraud";
                break;
            case 5:
                ft = "Data Breach";
                break;
            case 6:
                ft="Bully";
                bullyinp="yes";
                System.out.println("I’m sorry you’re dealing with this. You’re not alone, and it’s okay to ask for help. Your feelings matter.");
            case 7:
                ft="Teacher Complain";
                default:
                System.out.println("Invalid choice. Please run the program again and select a valid option.");
                sc.close();
                return;
            }
            
            System.out.println("\nIs it a Money Or Password scam?(yes/no)");
            String ms = sc.nextLine().trim().toLowerCase();
            String moneys=sc.nextLine().trim().toLowerCase();
            ms=moneys;
            if(ms==null)
            {
                ms = sc.nextLine().trim().toLowerCase();
            }
        boolean moneyScam;
        if (ms.equals("yes")) {
            moneyScam = true;
        } else if (ms.equals("no")) {
            moneyScam = false;
        } else {
            System.out.println("Invalid input for money scam question. Please answer 'yes' or 'no'.");
            sc.close();
            return;
        }
        if(moneyScam)
        {
            System.out.println("Contact your nearest police station:\nHowrah Police Station- +91 033-2641-1750\nBally Police Station- +91 033-2453-6467\nAlipore Police Station- +91 033-2479-1021\nBehala Police Station- +91 033-2600-2249");
        }
        if(bullyinp.equals("yes"))
        {
            System.out.println("Please upload a screenshot of the bullying");
            
        }
        // Step 3: Mental state
        
        ob.writeToFile("A Student is suffering from "+ft+" ");
        if(moneyScam)
        {
            ob.writeToFile("Student Lost his Money due to the Scam ");
        }
        // Print Summary
        System.out.println("\nSummary of your answers:");
        System.out.println("Fraud Type: " + ft);
        System.out.println("Involved Money Scam: " + (moneyScam ? "Yes" : "No"));
        
        }
    }
