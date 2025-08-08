import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class teacherid
{
    public static void school()
    {
        Scanner sc=new Scanner(System.in);
        String name[]={"M.C.Kejriwal Vidyapeeth,Liluah","Agrasain balika siksha sadan","La Martiniere for Boys", "Loudon Street", "La Martiniere for Girls", "Rawdon Street", "Salt Lake School", "Salt Lake City", "Calcutta International School", "Anandapur", "The Heritage School", "Madurdaha", "Modern High School for Girls", "Syed Amir Ali Avenue", "Loreto House", "Middleton Row", "Sri Aurobindo Institute of Education", "Salt Lake", "Gyan Bharati Vidyapith, Jorabagan", "Mahadevi Birla World Academy"};
        int l=name.length;
        for(int i=0;i<l;i++)
        {
            System.out.println((i+1)+" "+name[i]);
        }
        System.out.println("Enter School Number:");
        int a=sc.nextInt();
        System.out.println("Enter School Password:");
        int pass=sc.nextInt();
        String tname1=sc.nextLine();
        System.out.println("Enter Teachers Name:");
        String tname=sc.nextLine();
        try (BufferedReader reader = new BufferedReader(new FileReader("StudentInfo.txt"))) {
            String line;
            
            int i=0;
            while ((line = reader.readLine()) != null) {
                if(i==1)
                {
                if(line.equalsIgnoreCase(tname))
                {
                    System.exit(0);
                }
            }
                i++;
                if(i!=1)
                {
                System.out.println(line); // Print each line
            }
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error reading file: " + e.getMessage());
        }
    }
    
}